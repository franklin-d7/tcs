package com.devsoftec.jaap.cuenta.cuenta.application.find;

import com.devsoftec.jaap.shared.domain.bus.query.Query;

public record GetCuentaByIdQuery(String numeroCuenta) implements Query {
}
