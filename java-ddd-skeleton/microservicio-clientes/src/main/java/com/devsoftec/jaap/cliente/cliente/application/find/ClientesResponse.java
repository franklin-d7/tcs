package com.devsoftec.jaap.cliente.cliente.application.find;

import java.util.List;

import com.devsoftec.jaap.shared.domain.bus.query.Response;
import com.devsoftec.jaap.cliente.cliente.domain.Cliente;

public record ClientesResponse(List<ClienteResponse> clientes) implements Response {

    public static ClientesResponse fromList(List<Cliente> clientes) {
        return new ClientesResponse(clientes.stream().map(ClienteResponse::fromCliente).toList());
    }
}
