package com.devsoftec.jaap.cliente.cliente.application.create;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.cliente.cliente.ClienteModuleUnitTestCase;
import com.devsoftec.jaap.cliente.cliente.domain.Cliente;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteCreatedDomainEventMother;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteMother;
import com.devsoftec.jaap.cliente.cliente.domain.events.ClienteCreatedDomainEvent;

/**
 * Tests unitarios del handler de creación de clientes.
 *
 * Verifica que al ejecutar el comando se:
 * - Guarda el cliente en el repositorio
 * - Publica el evento de dominio ClienteCreatedDomainEvent
 */
class CreateClienteCommandHandlerShould extends ClienteModuleUnitTestCase {

    private CreateClienteCommandHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new CreateClienteCommandHandler(new ClienteCreator(repository, eventBus));
    }

    @Test
    void create_a_valid_cliente() {
        CreateClienteCommand command = CreateClienteCommandMother.random();

        Cliente cliente = ClienteMother.fromCommand(command);
        ClienteCreatedDomainEvent domainEvent = ClienteCreatedDomainEventMother.fromCliente(cliente);

        handler.handle(command);

        shouldHaveSaved(cliente);
        shouldHavePublished(domainEvent);
    }
}
