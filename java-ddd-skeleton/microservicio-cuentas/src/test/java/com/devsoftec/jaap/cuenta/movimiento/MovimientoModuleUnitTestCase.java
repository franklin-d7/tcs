package com.devsoftec.jaap.cuenta.movimiento;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;

import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;
import com.devsoftec.jaap.cuenta.cuenta.infrastructure.UnitTestCase;
import com.devsoftec.jaap.cuenta.movimiento.domain.Movimiento;
import com.devsoftec.jaap.cuenta.movimiento.domain.MovimientoRepository;

/**
 * Caso base para pruebas unitarias del módulo Movimiento.
 * Provee mocks del repositorio de movimientos y del repositorio de cuentas.
 */
public abstract class MovimientoModuleUnitTestCase extends UnitTestCase {

    protected MovimientoRepository movimientoRepository;
    protected CuentaRepository cuentaRepository;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        movimientoRepository = mock(MovimientoRepository.class);
        cuentaRepository = mock(CuentaRepository.class);
    }

    public void shouldHaveSavedMovimiento(Movimiento movimiento) {
        verify(movimientoRepository, atLeastOnce()).save(movimiento);
    }
}
