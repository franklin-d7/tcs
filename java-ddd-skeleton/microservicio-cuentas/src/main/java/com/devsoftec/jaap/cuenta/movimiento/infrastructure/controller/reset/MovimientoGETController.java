package com.devsoftec.jaap.cuenta.movimiento.infrastructure.controller.reset;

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
import com.devsoftec.jaap.cuenta.movimiento.application.find.GetAllMovimientosQuery;
import com.devsoftec.jaap.cuenta.movimiento.application.find.MovimientoResponse;
import com.devsoftec.jaap.cuenta.movimiento.application.find.MovimientosResponse;

@RestController
public final class MovimientoGETController extends ApiController {

    public MovimientoGETController(QueryBus queryBus, CommandBus commandBus) {
        super(queryBus, commandBus);
    }

    @GetMapping("/api/movimientos")
    public ResponseEntity<List<MovimientoResponse>> getAll() {
        MovimientosResponse response = ask(new GetAllMovimientosQuery());
        return ResponseEntity.ok(response.movimientos());
    }

    @Override
    public HashMap<Class<? extends DomainError>, HttpStatus> errorMapping() {
        return new HashMap<>();
    }
}
