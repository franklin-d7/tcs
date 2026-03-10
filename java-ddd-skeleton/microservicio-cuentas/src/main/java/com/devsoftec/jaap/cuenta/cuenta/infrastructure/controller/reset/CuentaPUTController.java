package com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller.reset;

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
import com.devsoftec.jaap.cuenta.cuenta.application.update.UpdateCuentaCommand;
import com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller.RequestCuenta;

@RestController
public final class CuentaPUTController extends ApiController {

    public CuentaPUTController(QueryBus queryBus, CommandBus commandBus) {
        super(queryBus, commandBus);
    }

    @PutMapping("/api/cuentas/{numeroCuenta}")
    public ResponseEntity<Void> update(@PathVariable String numeroCuenta, @RequestBody RequestCuenta request) {
        dispatch(new UpdateCuentaCommand(
                numeroCuenta,
                request.tipoCuenta(),
                request.saldoInicial(),
                request.estado() != null ? request.estado() : true,
                request.clienteId()));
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
