package com.devsoftec.jaap.cliente.cliente.application.find;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.cliente.cliente.ClienteModuleUnitTestCase;
import com.devsoftec.jaap.cliente.cliente.domain.Cliente;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteMother;

/**
 * Tests unitarios del handler de búsqueda de todos los clientes.
 *
 * Verifica que:
 * - Retorna la lista completa de clientes existentes
 * - Retorna lista vacía cuando no hay clientes
 */
class GetAllClientesQueryHandlerShould extends ClienteModuleUnitTestCase {

	private GetAllClientesQueryHandler handler;

	@BeforeEach
	protected void setUp() {
		super.setUp();
		handler = new GetAllClientesQueryHandler(new ClienteFinderAll(repository));
	}

	@Test
	void find_all_existing_clientes() {
		List<Cliente> clientes = List.of(ClienteMother.random(), ClienteMother.random());
		when(repository.findAll()).thenReturn(clientes);

		GetAllClientesQuery query = new GetAllClientesQuery();
		ClientesResponse response = handler.handle(query);

		assertEquals(2, response.clientes().size());
	}

	@Test
	void return_empty_list_when_no_clientes_exist() {
		when(repository.findAll()).thenReturn(List.of());

		GetAllClientesQuery query = new GetAllClientesQuery();
		ClientesResponse response = handler.handle(query);

		assertEquals(0, response.clientes().size());
	}
}
