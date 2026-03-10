package com.devsoftec.jaap.cliente.cliente.infrastructure.controller.reset;

import java.io.IOException;
import java.util.HashMap;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.shared.domain.DomainError;
import com.devsoftec.jaap.shared.domain.Logger;
import com.devsoftec.jaap.shared.domain.ResourceAlreadyExists;
import com.devsoftec.jaap.shared.domain.bus.command.CommandBus;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.infrastructure.spring.ApiController;
import com.devsoftec.jaap.shared.infrastructure.validation.ValidationResponse;
import com.devsoftec.jaap.shared.infrastructure.validation.Validator;
import com.devsoftec.jaap.shared.infrastructure.validation.ValidatorNotExist;
import com.devsoftec.jaap.cliente.cliente.application.create.CreateClienteCommand;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteRepository;
import com.devsoftec.jaap.cliente.cliente.infrastructure.controller.RequestCliente;

@RestController
public final class ClientePOSTController extends ApiController {

	private final ClienteRepository repository;
	private final Logger logger;

	public ClientePOSTController(QueryBus queryBus, CommandBus commandBus, ClienteRepository repository,
			Logger logger) {
		super(queryBus, commandBus);
		this.repository = repository;
		this.logger = logger;
	}

	private final HashMap<String, String> rules = new HashMap<>() {
		{
			put("id", "required|not_empty|uuid");
			put("nombre", "required|not_empty|max:255");
			put("contrasena", "required|not_empty");
		}
	};

	@PostMapping("/api/clientes")
	public ResponseEntity<?> createCliente(@RequestBody RequestCliente request)
			throws IOException, ValidatorNotExist {
		logger.info("Creating cliente");
		ObjectMapper objectMapper = new ObjectMapper();
		String requestJson = objectMapper.writeValueAsString(request);
		ValidationResponse validationResponse = Validator.validate(requestJson, rules, repository);

		if (validationResponse.hasErrors()) {
			return ResponseEntity.badRequest().body(validationResponse.errors());
		}

		dispatch(new CreateClienteCommand(
				request.id(),
				request.nombre(),
				request.genero(),
				request.edad(),
				request.direccion(),
				request.telefono(),
				request.contrasena(),
				request.estado() != null ? request.estado() : true));

		return ResponseEntity.status(HttpStatus.CREATED).build();
	}

	@Override
	public HashMap<Class<? extends DomainError>, HttpStatus> errorMapping() {
		return new HashMap<>() {
			{
				put(ResourceAlreadyExists.class, HttpStatus.CONFLICT);
			}
		};
	}
}
