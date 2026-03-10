package com.devsoftec.jaap.cuenta.movimiento.application.find;

import java.util.List;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.query.QueryHandler;
import com.devsoftec.jaap.cuenta.movimiento.domain.MovimientoRepository;

@Service
public class GetAllMovimientosQueryHandler
        implements QueryHandler<GetAllMovimientosQuery, MovimientosResponse> {

    private final MovimientoRepository repository;

    public GetAllMovimientosQueryHandler(MovimientoRepository repository) {
        this.repository = repository;
    }

    @Override
    public MovimientosResponse handle(GetAllMovimientosQuery query) {
        List<MovimientoResponse> movimientos = repository.findAll()
                .stream()
                .map(MovimientoResponse::from)
                .toList();
        return new MovimientosResponse(movimientos);
    }
}
