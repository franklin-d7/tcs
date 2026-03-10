package com.devsoftec.jaap.cuenta.cuenta.application.create;

import java.math.BigDecimal;

import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;
import com.devsoftec.jaap.cuenta.shared.domain.UuidMother;

/**
 * Object Mother para CreateCuentaCommand.
 */
public final class CreateCuentaCommandMother {

    public static CreateCuentaCommand create(
            String numeroCuenta,
            String tipoCuenta,
            BigDecimal saldoInicial,
            Boolean estado,
            String clienteId) {
        return new CreateCuentaCommand(numeroCuenta, tipoCuenta, saldoInicial, estado, clienteId);
    }

    public static CreateCuentaCommand random() {
        return create(
                MotherCreator.random().number().digits(6),
                MotherCreator.random().options().option("Ahorros", "Corriente"),
                BigDecimal.valueOf(MotherCreator.random().number().numberBetween(100, 10000)),
                true,
                UuidMother.generate());
    }
}
