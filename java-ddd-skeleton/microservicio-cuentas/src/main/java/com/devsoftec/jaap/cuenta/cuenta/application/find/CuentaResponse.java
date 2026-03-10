package com.devsoftec.jaap.cuenta.cuenta.application.find;

import java.math.BigDecimal;

import com.devsoftec.jaap.shared.domain.bus.query.Response;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;

public record CuentaResponse(
        String numeroCuenta,
        String tipoCuenta,
        BigDecimal saldoInicial,
        Boolean estado,
        String clienteId) implements Response {

    public static CuentaResponse fromCuenta(Cuenta c) {
        return new CuentaResponse(
                c.numeroCuenta(),
                c.tipoCuenta(),
                c.saldoInicial(),
                c.estado(),
                c.clienteId());
    }
}
