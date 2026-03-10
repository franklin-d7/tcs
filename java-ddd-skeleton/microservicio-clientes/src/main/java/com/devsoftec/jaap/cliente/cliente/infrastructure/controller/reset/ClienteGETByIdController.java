package com.devsoftec.jaap.cliente.cliente.infrastructure.controller.reset;

import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.shared.domain.DomainError;
import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.bus.command.CommandBus;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.infrastructure.spring.ApiController;
import com.devsoftec.jaap.cliente.cliente.application.find.ClienteResponse;
import com.devsoftec.jaap.cliente.cliente.application.find.GetClienteByIdQuery;

@RestController
public final class ClienteGETByIdController extends ApiController {

	public ClienteGETByIdController(QueryBus queryBus, CommandBus commandBus) {
		super(queryBus, commandBus);
	}

	@GetMapping("/api/clientes/{id}")
	public ResponseEntity<ClienteResponse> getById(@PathVariable String id) {
		ClienteResponse response = ask(new GetClienteByIdQuery(id));
		return ResponseEntity.ok(response);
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
