package com.devsoftec.jaap.cuenta.cuenta.application.delete;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.cuenta.cuenta.CuentaModuleUnitTestCase;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaMother;
import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;

/**
 * Tests unitarios del handler de eliminación de cuentas.
 *
 * Verifica que:
 * - Elimina correctamente una cuenta existente
 * - Lanza ResourceNotExist cuando la cuenta no existe
 */
class DeleteCuentaCommandHandlerShould extends CuentaModuleUnitTestCase {

    private DeleteCuentaCommandHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new DeleteCuentaCommandHandler(new CuentaDeleter(repository));
    }

    @Test
    void delete_an_existing_cuenta() {
        Cuenta cuenta = CuentaMother.random();
        String numeroCuenta = cuenta.numeroCuenta();
        when(repository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.of(cuenta));

        DeleteCuentaCommand command = new DeleteCuentaCommand(numeroCuenta);
        handler.handle(command);

        shouldHaveDeleted(new CuentaId(numeroCuenta));
    }

    @Test
    void throw_exception_when_cuenta_not_found() {
        String numeroCuenta = MotherCreator.random().number().digits(6);
        when(repository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.empty());

        DeleteCuentaCommand command = new DeleteCuentaCommand(numeroCuenta);

        assertThrows(ResourceNotExist.class, () -> handler.handle(command));
    }
}
