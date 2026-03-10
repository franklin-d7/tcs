package com.devsoftec.jaap.cuenta.cuenta;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;

import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaRepository;
import com.devsoftec.jaap.cuenta.cuenta.infrastructure.UnitTestCase;

/**
 * Caso base para pruebas unitarias del módulo Cuenta.
 * Extiende UnitTestCase y añade mock del repositorio de cuentas.
 */
public abstract class CuentaModuleUnitTestCase extends UnitTestCase {

    protected CuentaRepository repository;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        repository = mock(CuentaRepository.class);
    }

    public void shouldHaveSaved(Cuenta cuenta) {
        verify(repository, atLeastOnce()).save(cuenta);
    }

    public void shouldHaveDeleted(CuentaId id) {
        verify(repository, atLeastOnce()).delete(id);
    }
}
