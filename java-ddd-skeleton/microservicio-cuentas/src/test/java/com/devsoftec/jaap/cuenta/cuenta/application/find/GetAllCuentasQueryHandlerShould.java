package com.devsoftec.jaap.cuenta.cuenta.application.find;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.cuenta.cuenta.CuentaModuleUnitTestCase;
import com.devsoftec.jaap.cuenta.cuenta.domain.Cuenta;
import com.devsoftec.jaap.cuenta.cuenta.domain.CuentaMother;

/**
 * Tests unitarios del handler de búsqueda de todas las cuentas.
 *
 * Verifica que:
 * - Retorna la lista completa de cuentas existentes
 * - Retorna lista vacía cuando no hay cuentas
 */
class GetAllCuentasQueryHandlerShould extends CuentaModuleUnitTestCase {

    private GetAllCuentasQueryHandler handler;

    @BeforeEach
    protected void setUp() {
        super.setUp();
        handler = new GetAllCuentasQueryHandler(new CuentaFinderAll(repository));
    }

    @Test
    void find_all_existing_cuentas() {
        List<Cuenta> cuentas = List.of(CuentaMother.random(), CuentaMother.random());
        when(repository.findAll()).thenReturn(cuentas);

        GetAllCuentasQuery query = new GetAllCuentasQuery();
        CuentasResponse response = handler.handle(query);

        assertEquals(2, response.cuentas().size());
    }

    @Test
    void return_empty_list_when_no_cuentas_exist() {
        when(repository.findAll()).thenReturn(List.of());

        GetAllCuentasQuery query = new GetAllCuentasQuery();
        CuentasResponse response = handler.handle(query);

        assertEquals(0, response.cuentas().size());
    }
}
