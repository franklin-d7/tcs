package com.devsoftec.jaap.cuenta.cuenta.domain;

import java.math.BigDecimal;

import com.devsoftec.jaap.cuenta.cuenta.application.create.CreateCuentaCommand;
import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;
import com.devsoftec.jaap.cuenta.shared.domain.UuidMother;

/**
 * Object Mother para la entidad Cuenta.
 * Permite construir instancias de Cuenta listas para usar en los tests.
 */
public final class CuentaMother {

    public static Cuenta create(
            String numeroCuenta,
            String tipoCuenta,
            BigDecimal saldoInicial,
            Boolean estado,
            String clienteId) {
        return new Cuenta(numeroCuenta, tipoCuenta, saldoInicial, estado, clienteId);
    }

    /**
     * Crea una Cuenta a partir de los datos de un CreateCuentaCommand.
     * Útil para verificar que el handler guardó correctamente la entidad.
     */
    public static Cuenta fromCommand(CreateCuentaCommand command) {
        return create(
                command.numeroCuenta(),
                command.tipoCuenta(),
                command.saldoInicial(),
                command.estado(),
                command.clienteId());
    }

    /** Crea una Cuenta con datos aleatorios. */
    public static Cuenta random() {
        return create(
                MotherCreator.random().number().digits(6),
                MotherCreator.random().options().option("Ahorros", "Corriente"),
                BigDecimal.valueOf(MotherCreator.random().number().numberBetween(100, 10000)),
                true,
                UuidMother.generate());
    }
}
