package com.devsoftec.jaap.cuenta.cuenta.application.find;

import java.util.List;

import com.devsoftec.jaap.shared.domain.bus.query.Response;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;

public record CuentasResponse(List<CuentaResponse> cuentas) implements Response {

    public static CuentasResponse fromList(List<Cuenta> cuentas) {
        return new CuentasResponse(cuentas.stream().map(CuentaResponse::fromCuenta).toList());
    }
}
