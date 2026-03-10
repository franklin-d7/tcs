package com.devsoftec.jaap.cliente.cliente.application.find;

import com.devsoftec.jaap.shared.domain.bus.query.Response;
import com.devsoftec.jaap.cliente.cliente.domain.Cliente;

public record ClienteResponse(
		String id,
		String nombre,
		String genero,
		Integer edad,
		String direccion,
		String telefono,
		String contrasena,
		Boolean estado) implements Response {

	public static ClienteResponse fromCliente(Cliente c) {
		return new ClienteResponse(
				c.id().value(),
				c.nombre().value(),
				c.genero() != null ? c.genero().value() : null,
				c.edad() != null ? c.edad().value() : null,
				c.direccion() != null ? c.direccion().value() : null,
				c.telefono() != null ? c.telefono().value() : null,
				c.contrasena() != null ? c.contrasena().value() : null,
				c.estado() != null ? c.estado().value() : null);
	}
}
