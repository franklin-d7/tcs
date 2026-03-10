package com.devsoftec.jaap.cliente.cliente.infrastructure.controller.reset;

import java.util.HashMap;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.shared.domain.DomainError;
import com.devsoftec.jaap.shared.domain.bus.command.CommandBus;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.infrastructure.spring.ApiController;
import com.devsoftec.jaap.cliente.cliente.application.find.ClienteResponse;
import com.devsoftec.jaap.cliente.cliente.application.find.ClientesResponse;
import com.devsoftec.jaap.cliente.cliente.application.find.GetAllClientesQuery;

@RestController
public final class ClienteGETController extends ApiController {

	public ClienteGETController(QueryBus queryBus, CommandBus commandBus) {
		super(queryBus, commandBus);
	}

	@GetMapping("/api/clientes")
	public ResponseEntity<List<ClienteResponse>> getAll() {
		ClientesResponse response = ask(new GetAllClientesQuery());
		return ResponseEntity.ok(response.clientes());
	}

	@Override
	public HashMap<Class<? extends DomainError>, HttpStatus> errorMapping() {
		return new HashMap<>();
	}
}
