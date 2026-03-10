package com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller.reset;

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
import com.devsoftec.jaap.cuenta.cuenta.application.find.CuentaResponse;
import com.devsoftec.jaap.cuenta.cuenta.application.find.GetCuentaByIdQuery;

@RestController
public final class CuentaGETByIdController extends ApiController {

    public CuentaGETByIdController(QueryBus queryBus, CommandBus commandBus) {
        super(queryBus, commandBus);
    }

    @GetMapping("/api/cuentas/{numeroCuenta}")
    public ResponseEntity<CuentaResponse> getById(@PathVariable String numeroCuenta) {
        CuentaResponse response = ask(new GetCuentaByIdQuery(numeroCuenta));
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
