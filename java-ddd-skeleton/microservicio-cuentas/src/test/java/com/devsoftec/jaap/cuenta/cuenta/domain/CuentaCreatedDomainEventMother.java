package com.devsoftec.jaap.cuenta.cuenta.domain;

import com.devsoftec.jaap.cuenta.cuenta.domain.events.CuentaCreatedDomainEvent;
import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;

/**
 * Object Mother para CuentaCreatedDomainEvent.
 */
public final class CuentaCreatedDomainEventMother {

    public static CuentaCreatedDomainEvent create(String numeroCuenta, String tipoCuenta) {
        return new CuentaCreatedDomainEvent(numeroCuenta, tipoCuenta);
    }

    public static CuentaCreatedDomainEvent fromCuenta(Cuenta cuenta) {
        return create(cuenta.numeroCuenta(), cuenta.tipoCuenta());
    }

    public static CuentaCreatedDomainEvent random() {
        return create(
                MotherCreator.random().number().digits(6),
                MotherCreator.random().options().option("Ahorros", "Corriente"));
    }
}
