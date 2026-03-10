package com.devsoftec.jaap.cuenta.movimiento.infrastructure.controller.reset;

import java.math.BigDecimal;
import java.util.HashMap;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.devsoftec.jaap.shared.domain.DomainError;
import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.bus.command.CommandBus;
import com.devsoftec.jaap.shared.domain.bus.query.QueryBus;
import com.devsoftec.jaap.shared.infrastructure.spring.ApiController;
import com.devsoftec.jaap.cuenta.movimiento.application.create.MovimientoCreator;
import com.devsoftec.jaap.cuenta.movimiento.application.find.MovimientoResponse;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.movimiento.infrastructure.controller.RequestMovimiento;

@RestController
public final class MovimientoPOSTController extends ApiController {

    private final MovimientoCreator creator;

    public MovimientoPOSTController(QueryBus queryBus, CommandBus commandBus, MovimientoCreator creator) {
        super(queryBus, commandBus);
        this.creator = creator;
    }

    @PostMapping("/api/movimientos")
    public ResponseEntity<?> create(@RequestBody RequestMovimiento request) {
        if (request.numeroCuenta() == null || request.numeroCuenta().isBlank()
                || request.valor() == null || request.valor().isBlank()) {
            return ResponseEntity.badRequest().body("numeroCuenta and valor are required");
        }

        BigDecimal valor = new BigDecimal(request.valor());
        Movimiento movimiento = creator.create(request.numeroCuenta(), valor);
        return ResponseEntity.status(HttpStatus.CREATED).body(MovimientoResponse.from(movimiento));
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
