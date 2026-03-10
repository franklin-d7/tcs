package com.devsoftec.jaap.cuenta.movimiento.application.find;

import java.util.List;

import com.devsoftec.jaap.shared.domain.bus.query.Response;

public record MovimientosResponse(List<MovimientoResponse> movimientos) implements Response {
}
