package com.devsoftec.jaap.cliente.cliente.infrastructure.controller.reset;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.shared.domain.DomainError;
import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.bus.command.CommandBus;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.infrastructure.spring.ApiController;
import com.devsoftec.jaap.cliente.cliente.application.update.UpdateClienteCommand;
import com.devsoftec.jaap.cliente.cliente.infrastructure.controller.RequestCliente;

@RestController
public final class ClientePUTController extends ApiController {

	public ClientePUTController(QueryBus queryBus, CommandBus commandBus) {
		super(queryBus, commandBus);
	}

	@PutMapping("/api/clientes/{id}")
	public ResponseEntity<Void> update(@PathVariable String id, @RequestBody RequestCliente request) {
		dispatch(new UpdateClienteCommand(
				id,
				request.nombre(),
				request.genero(),
				request.edad(),
				request.direccion(),
				request.telefono(),
				request.contrasena(),
				request.estado() != null ? request.estado() : true));
		return ResponseEntity.ok().build();
	}

	@Override
	public HashMap<Class<? extends DomainError>, HttpStatus> errorMapping() {
		return new HashMap<>() {
			{
				put(ResourceNotExist.class, HttpStatus.NOT_FOUND);
			}
		};
	}
}
