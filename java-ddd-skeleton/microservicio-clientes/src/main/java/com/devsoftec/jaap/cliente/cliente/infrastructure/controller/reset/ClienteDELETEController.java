package com.devsoftec.jaap.cliente.cliente.infrastructure.controller.reset;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.shared.domain.DomainError;
import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.bus.command.CommandBus;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.infrastructure.spring.ApiController;
import com.devsoftec.jaap.cliente.cliente.application.delete.DeleteClienteCommand;

@RestController
public final class ClienteDELETEController extends ApiController {

	public ClienteDELETEController(QueryBus queryBus, CommandBus commandBus) {
		super(queryBus, commandBus);
	}

	@DeleteMapping("/api/clientes/{id}")
	public ResponseEntity<Void> delete(@PathVariable String id) {
		dispatch(new DeleteClienteCommand(id));
		return ResponseEntity.noContent().build();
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
