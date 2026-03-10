package com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller.reset;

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
import com.devsoftec.jaap.cuenta.cuenta.application.find.CuentaResponse;
import com.devsoftec.jaap.cuenta.cuenta.application.find.CuentasResponse;
import com.devsoftec.jaap.cuenta.cuenta.application.find.GetAllCuentasQuery;

@RestController
public final class CuentaGETController extends ApiController {

    public CuentaGETController(QueryBus queryBus, CommandBus commandBus) {
        super(queryBus, commandBus);
    }

    @GetMapping("/api/cuentas")
    public ResponseEntity<List<CuentaResponse>> getAll() {
        CuentasResponse response = ask(new GetAllCuentasQuery());
        return ResponseEntity.ok(response.cuentas());
    }

    @Override
    public HashMap<Class<? extends DomainError>, HttpStatus> errorMapping() {
        return new HashMap<>();
    }
}
