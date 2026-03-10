package com.devsoftec.jaap.cuenta.movimiento.application.create;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.movimiento.domain.MovimientoRepository;

@Service
public class MovimientoCreator {

	private final MovimientoRepository movimientoRepository;
	private final CuentaRepository cuentaRepository;

	public MovimientoCreator(MovimientoRepository movimientoRepository, CuentaRepository cuentaRepository) {
		this.movimientoRepository = movimientoRepository;
		this.cuentaRepository = cuentaRepository;
	}

	public Movimiento create(String numeroCuenta, BigDecimal valor) {
		Cuenta cuenta = cuentaRepository.search(new CuentaId(numeroCuenta))
				.orElseThrow(() -> new ResourceNotExist("cuenta", numeroCuenta));

		BigDecimal saldoActual = cuenta.saldoInicial();
		BigDecimal nuevoSaldo = saldoActual.add(valor);

		if (nuevoSaldo.compareTo(BigDecimal.ZERO) < 0) {
			throw new IllegalStateException("Saldo no disponible");
		}

		String tipo = valor.compareTo(BigDecimal.ZERO) >= 0 ? "Depósito" : "Retiro";
		String id = UUID.randomUUID().toString();
		LocalDateTime fecha = LocalDateTime.now();

		cuenta.update(cuenta.tipoCuenta(), nuevoSaldo, cuenta.estado(), cuenta.clienteId());
		cuentaRepository.save(cuenta);
		Movimiento movimiento = new Movimiento(id, fecha, tipo, valor, nuevoSaldo, numeroCuenta);
		movimientoRepository.save(movimiento);

		return movimiento;
	}
}
