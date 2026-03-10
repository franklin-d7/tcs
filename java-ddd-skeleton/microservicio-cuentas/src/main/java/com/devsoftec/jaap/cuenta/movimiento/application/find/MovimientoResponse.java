package com.devsoftec.jaap.cuenta.movimiento.application.find;

import java.math.BigDecimal;

import com.devsoftec.jaap.shared.domain.bus.query.Response;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;

public record MovimientoResponse(
        String id,
        String fecha,
        String tipoMovimiento,
        BigDecimal valor,
        BigDecimal saldo,
        String numeroCuenta) implements Response {

    public static MovimientoResponse from(Movimiento m) {
        return new MovimientoResponse(
                m.id(),
                m.fecha() != null ? m.fecha().toString() : "",
                m.tipoMovimiento(),
                m.valor(),
                m.saldo(),
                m.numeroCuenta());
    }
}
