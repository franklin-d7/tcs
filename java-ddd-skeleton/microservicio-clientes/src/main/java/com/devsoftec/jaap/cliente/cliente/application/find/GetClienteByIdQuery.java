package com.devsoftec.jaap.cliente.cliente.application.find;

import com.devsoftec.jaap.shared.domain.bus.query.Query;

public record GetClienteByIdQuery(String id) implements Query {
}
