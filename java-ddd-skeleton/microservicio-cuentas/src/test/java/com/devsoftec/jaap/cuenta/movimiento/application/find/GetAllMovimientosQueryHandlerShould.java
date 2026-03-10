package com.devsoftec.jaap.cuenta.movimiento.application.find;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.cuenta.movimiento.MovimientoModuleUnitTestCase;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.movimiento.domain.MovimientoMother;

/**
 * Tests unitarios del handler de búsqueda de todos los movimientos.
 *
 * Verifica que:
 * - Retorna la lista completa de movimientos registrados
 * - Retorna lista vacía cuando no hay movimientos
 */
class GetAllMovimientosQueryHandlerShould extends MovimientoModuleUnitTestCase {

    private GetAllMovimientosQueryHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new GetAllMovimientosQueryHandler(movimientoRepository);
    }

    @Test
    void find_all_existing_movimientos() {
        List<Movimiento> movimientos = List.of(MovimientoMother.random(), MovimientoMother.random());
        when(movimientoRepository.findAll()).thenReturn(movimientos);

        GetAllMovimientosQuery query = new GetAllMovimientosQuery();
        MovimientosResponse response = handler.handle(query);

        assertEquals(2, response.movimientos().size());
    }

    @Test
    void return_empty_list_when_no_movimientos_exist() {
        when(movimientoRepository.findAll()).thenReturn(List.of());

        GetAllMovimientosQuery query = new GetAllMovimientosQuery();
        MovimientosResponse response = handler.handle(query);

        assertEquals(0, response.movimientos().size());
    }
}
