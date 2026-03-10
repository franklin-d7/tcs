package com.devsoftec.jaap.cuenta.movimiento.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;
import com.devsoftec.jaap.cuenta.shared.domain.UuidMother;

/**
 * Object Mother para la entidad Movimiento.
 */
public final class MovimientoMother {

    public static Movimiento create(
            String id,
            LocalDateTime fecha,
            String tipoMovimiento,
            BigDecimal valor,
            BigDecimal saldo,
            String numeroCuenta) {
        return new Movimiento(id, fecha, tipoMovimiento, valor, saldo, numeroCuenta);
    }

    /** Crea un movimiento de depósito aleatorio. */
    public static Movimiento deposito(String numeroCuenta) {
        BigDecimal valor = BigDecimal.valueOf(MotherCreator.random().number().numberBetween(10, 5000));
        BigDecimal saldo = BigDecimal.valueOf(MotherCreator.random().number().numberBetween(100, 10000));
        return create(
                UuidMother.generate(),
                LocalDateTime.now(),
                "Depósito",
                valor,
                saldo,
                numeroCuenta);
    }

    /** Crea un movimiento de retiro aleatorio. */
    public static Movimiento retiro(String numeroCuenta) {
        BigDecimal valor = BigDecimal.valueOf(MotherCreator.random().number().numberBetween(10, 500)).negate();
        BigDecimal saldo = BigDecimal.valueOf(MotherCreator.random().number().numberBetween(10, 5000));
        return create(
                UuidMother.generate(),
                LocalDateTime.now(),
                "Retiro",
                valor,
                saldo,
                numeroCuenta);
    }

    /** Crea un movimiento aleatorio. */
    public static Movimiento random() {
        String numeroCuenta = MotherCreator.random().number().digits(6);
        boolean esDeposito = MotherCreator.random().bool().bool();
        return esDeposito ? deposito(numeroCuenta) : retiro(numeroCuenta);
    }
}
