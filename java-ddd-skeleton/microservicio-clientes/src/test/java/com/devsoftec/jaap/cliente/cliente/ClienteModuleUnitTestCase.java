package com.devsoftec.jaap.cliente.cliente;

import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;

import com.devsoftec.jaap.cliente.cliente.domain.Cliente;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteRepository;
import com.devsoftec.jaap.cliente.cliente.infrastructure.UnitTestCase;

/**
 * Caso base para pruebas unitarias del módulo Cliente.
 * Extiende UnitTestCase y añade mock del repositorio de clientes.
 */
public abstract class ClienteModuleUnitTestCase extends UnitTestCase {

    protected ClienteRepository repository;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        repository = mock(ClienteRepository.class);
    }

    public void shouldHaveSaved(Cliente cliente) {
        verify(repository, atLeastOnce()).save(cliente);
    }

    public void shouldHaveDeleted(ClienteId id) {
        verify(repository, atLeastOnce()).delete(id);
    }
}
