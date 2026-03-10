package com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller.reset;

import java.util.HashMap;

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
import com.devsoftec.jaap.cuenta.cuenta.application.create.CreateCuentaCommand;
import com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller.RequestCuenta;

@RestController
public final class CuentaPOSTController extends ApiController {

	private final Logger logger;

	public CuentaPOSTController(QueryBus queryBus, CommandBus commandBus, Logger logger) {
		super(queryBus, commandBus);
		this.logger = logger;
	}

	@PostMapping("/api/cuentas")
	public ResponseEntity<?> createCuenta(@RequestBody RequestCuenta request) {
		logger.info("Creating cuenta");

		if (request.numeroCuenta() == null || request.numeroCuenta().isBlank()
				|| request.tipoCuenta() == null || request.tipoCuenta().isBlank()) {
			return ResponseEntity.badRequest().body("numeroCuenta and tipoCuenta are required");
		}

		dispatch(new CreateCuentaCommand(
				request.numeroCuenta(),
				request.tipoCuenta(),
				request.saldoInicial(),
				request.estado() != null ? request.estado() : true,
				request.clienteId()));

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
