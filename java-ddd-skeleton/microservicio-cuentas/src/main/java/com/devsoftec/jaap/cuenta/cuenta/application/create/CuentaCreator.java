package com.devsoftec.jaap.cuenta.cuenta.application.create;

import java.math.BigDecimal;

import com.devsoftec.jaap.shared.domain.ResourceAlreadyExists;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.event.EventBus;
import com.devsoftec.jaap.cuenta.cuenta.domain.*;

@Service
public final class CuentaCreator {

	private final CuentaRepository repository;
	private final EventBus eventBus;

	public CuentaCreator(CuentaRepository repository, EventBus eventBus) {
		this.repository = repository;
		this.eventBus = eventBus;
	}

	public void create(String numeroCuenta, String tipoCuenta, BigDecimal saldoInicial,
			Boolean estado, String clienteId) {
		repository
				.search(new CuentaId(numeroCuenta))
				.ifPresent(c -> {
					throw new ResourceAlreadyExists("cuenta", "numeroCuenta", numeroCuenta);
				});
		Cuenta cuenta = Cuenta.create(numeroCuenta, tipoCuenta, saldoInicial, estado, clienteId);
		repository.save(cuenta);
		eventBus.publish(cuenta.pullDomainEvents());
	}
}
