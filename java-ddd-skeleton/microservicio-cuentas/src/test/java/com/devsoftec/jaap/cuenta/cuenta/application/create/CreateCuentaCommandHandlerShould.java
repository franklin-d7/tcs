package com.devsoftec.jaap.cuenta.cuenta.application.create;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.cuenta.cuenta.CuentaModuleUnitTestCase;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaCreatedDomainEventMother;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaMother;
import com.devsoftec.jaap.cuenta.cuenta.domain.events.CuentaCreatedDomainEvent;

/**
 * Tests unitarios del handler de creación de cuentas.
 *
 * Verifica que al ejecutar el comando se:
 * - Guarda la cuenta en el repositorio
 * - Publica el evento de dominio CuentaCreatedDomainEvent
 */
class CreateCuentaCommandHandlerShould extends CuentaModuleUnitTestCase {

    private CreateCuentaCommandHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new CreateCuentaCommandHandler(new CuentaCreator(repository, eventBus));
    }

    @Test
    void create_a_valid_cuenta() {
        CreateCuentaCommand command = CreateCuentaCommandMother.random();

        Cuenta cuenta = CuentaMother.fromCommand(command);
        CuentaCreatedDomainEvent domainEvent = CuentaCreatedDomainEventMother.fromCuenta(cuenta);

        handler.handle(command);

        shouldHaveSaved(cuenta);
        shouldHavePublished(domainEvent);
    }
}
