package com.devsoftec.jaap.cuenta.movimiento.application.create;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaMother;
import com.devsoftec.jaap.cuenta.movimiento.MovimientoModuleUnitTestCase;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;

/**
 * Tests unitarios del handler de creación de movimientos.
 *
 * Verifica que:
 * - Registra correctamente un depósito, actualizando saldo y guardando
 * movimiento
 * - Registra correctamente un retiro con saldo suficiente
 * - Lanza IllegalStateException cuando el saldo es insuficiente para un retiro
 * - Lanza ResourceNotExist cuando la cuenta no existe
 */
class CreateMovimientoCommandHandlerShould extends MovimientoModuleUnitTestCase {

	private CreateMovimientoCommandHandler handler;

	@BeforeEach
	protected void setUp() {
		super.setUp();
		handler = new CreateMovimientoCommandHandler(
				new MovimientoCreator(movimientoRepository, cuentaRepository));
	}

	@Test
	void create_a_valid_deposito() {
		Cuenta cuenta = CuentaMother.random();
		String numeroCuenta = cuenta.numeroCuenta();
		when(cuentaRepository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.of(cuenta));

		BigDecimal valorDeposito = BigDecimal.valueOf(500);
		CreateMovimientoCommand command = new CreateMovimientoCommand(numeroCuenta, valorDeposito);
		handler.handle(command);

		// Verifica que se guardó el movimiento
		verify(movimientoRepository, atLeastOnce()).save(any(Movimiento.class));
		// Verifica que se actualizó la cuenta con el nuevo saldo
		verify(cuentaRepository, atLeastOnce()).save(cuenta);
	}

	@Test
	void create_a_valid_retiro_with_sufficient_balance() {
		Cuenta cuenta = new Cuenta("123456", "Ahorros", BigDecimal.valueOf(1000), true, "cliente-id");
		when(cuentaRepository.search(new CuentaId("123456"))).thenReturn(Optional.of(cuenta));

		BigDecimal valorRetiro = BigDecimal.valueOf(-300);
		CreateMovimientoCommand command = new CreateMovimientoCommand("123456", valorRetiro);
		handler.handle(command);

		verify(movimientoRepository, atLeastOnce()).save(any(Movimiento.class));
		verify(cuentaRepository, atLeastOnce()).save(cuenta);
	}

	@Test
	void throw_exception_when_insufficient_balance() {
		Cuenta cuenta = new Cuenta("123456", "Ahorros", BigDecimal.valueOf(100), true, "cliente-id");
		when(cuentaRepository.search(new CuentaId("123456"))).thenReturn(Optional.of(cuenta));

		BigDecimal valorRetiro = BigDecimal.valueOf(-500);
		CreateMovimientoCommand command = new CreateMovimientoCommand("123456", valorRetiro);

		assertThrows(IllegalStateException.class, () -> handler.handle(command));
	}

	@Test
	void throw_exception_when_cuenta_not_found() {
		String numeroCuenta = MotherCreator.random().number().digits(6);
		when(cuentaRepository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.empty());

		CreateMovimientoCommand command = new CreateMovimientoCommand(numeroCuenta, BigDecimal.valueOf(100));

		assertThrows(ResourceNotExist.class, () -> handler.handle(command));
	}
}
