package com.devsoftec.jaap.cuenta.cuenta.application.find;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
 * Tests unitarios del handler de búsqueda de cuenta por número.
 *
 * Verifica que:
 * - Retorna la respuesta correcta cuando la cuenta existe
 * - Lanza ResourceNotExist cuando la cuenta no existe
 */
class GetCuentaByIdQueryHandlerShould extends CuentaModuleUnitTestCase {

    private GetCuentaByIdQueryHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new GetCuentaByIdQueryHandler(new CuentaFinderById(repository));
    }

    @Test
    void find_an_existing_cuenta() {
        Cuenta cuenta = CuentaMother.random();
        String numeroCuenta = cuenta.numeroCuenta();
        when(repository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.of(cuenta));

        GetCuentaByIdQuery query = new GetCuentaByIdQuery(numeroCuenta);
        CuentaResponse response = handler.handle(query);

        assertEquals(numeroCuenta, response.numeroCuenta());
        assertEquals(cuenta.tipoCuenta(), response.tipoCuenta());
        assertEquals(cuenta.saldoInicial(), response.saldoInicial());
    }

    @Test
    void throw_exception_when_cuenta_not_found() {
        String numeroCuenta = MotherCreator.random().number().digits(6);
        when(repository.search(new CuentaId(numeroCuenta))).thenReturn(Optional.empty());

        GetCuentaByIdQuery query = new GetCuentaByIdQuery(numeroCuenta);

        assertThrows(ResourceNotExist.class, () -> handler.handle(query));
    }
}
