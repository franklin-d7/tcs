package com.devsoftec.jaap.cuenta.movimiento.domain;

import java.time.LocalDateTime;
import java.util.List;

import com.devsoftec.jaap.shared.domain.Repository;

public interface MovimientoRepository extends Repository {

    void save(Movimiento movimiento);

    List<Movimiento> findAll();

    List<Movimiento> findByCuentasAndDateRange(List<String> numeroCuentas,
            LocalDateTime fechaInicio, LocalDateTime fechaFin);
}
