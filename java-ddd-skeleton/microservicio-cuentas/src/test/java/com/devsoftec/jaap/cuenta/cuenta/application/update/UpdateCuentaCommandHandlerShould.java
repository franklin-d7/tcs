package com.devsoftec.jaap.cuenta.cuenta.application.update;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.atLeastOnce;
import static org.mockito.Mockito.when;

import java.math.BigDecimal;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.cuenta.cuenta.CuentaModuleUnitTestCase;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaId;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaMother;
import com.devsoftec.jaap.cuenta.shared.domain.MotherCreator;
import com.devsoftec.jaap.cuenta.shared.domain.UuidMother;

/**
 * Tests unitarios del handler de actualización de cuentas.
 *
 * Verifica que:
 * - Actualiza correctamente una cuenta existente (se guarda en repositorio)
 * - Lanza ResourceNotExist cuando la cuenta no existe
 */
class UpdateCuentaCommandHandlerShould extends CuentaModuleUnitTestCase {

    private UpdateCuentaCommandHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new UpdateCuentaCommandHandler(new CuentaUpdater(repository));
    }

    @Test
    void update_an_existing_cuenta() {
        Cuenta cuenta = CuentaMother.random();
        String numeroCuenta = cuenta.numeroCuenta();
        when(repository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.of(cuenta));

        UpdateCuentaCommand command = new UpdateCuentaCommand(
                numeroCuenta,
                MotherCreator.random().options().option("Ahorros", "Corriente"),
                BigDecimal.valueOf(MotherCreator.random().number().numberBetween(100, 10000)),
                true,
                UuidMother.generate());

        handler.handle(command);

        // Verifica que el repositorio recibió la llamada save con la cuenta actualizada
        verify(repository, atLeastOnce()).save(cuenta);
    }

    @Test
    void throw_exception_when_cuenta_not_found() {
        String numeroCuenta = MotherCreator.random().number().digits(6);
        when(repository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.empty());

        UpdateCuentaCommand command = new UpdateCuentaCommand(
                numeroCuenta,
                "Ahorros",
                BigDecimal.valueOf(500),
                true,
                UuidMother.generate());

        assertThrows(ResourceNotExist.class, () -> handler.handle(command));
    }
}
