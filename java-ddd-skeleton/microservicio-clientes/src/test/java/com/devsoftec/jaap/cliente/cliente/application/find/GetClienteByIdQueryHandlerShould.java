package com.devsoftec.jaap.cliente.cliente.application.find;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.cliente.cliente.ClienteModuleUnitTestCase;
import com.devsoftec.jaap.cliente.cliente.domain.Cliente;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteIdMother;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteMother;

/**
 * Tests unitarios del handler de búsqueda de cliente por ID.
 *
 * Verifica que:
 * - Retorna la respuesta correcta cuando el cliente existe
 * - Lanza ResourceNotExist cuando el cliente no existe
 */
class GetClienteByIdQueryHandlerShould extends ClienteModuleUnitTestCase {

	private GetClienteByIdQueryHandler handler;

	@BeforeEach
	protected void setUp() {
		super.setUp();
		handler = new GetClienteByIdQueryHandler(new ClienteFinderById(repository));
	}

	@Test
	void find_an_existing_cliente() {
		Cliente cliente = ClienteMother.random();
		ClienteId id = cliente.id();
		when(repository.search(id)).thenReturn(Optional.of(cliente));

		GetClienteByIdQuery query = new GetClienteByIdQuery(id.value());
		ClienteResponse response = handler.handle(query);

		assertEquals(id.value(), response.id());
		assertEquals(cliente.nombre().value(), response.nombre());
	}

	@Test
	void throw_exception_when_cliente_not_found() {
		ClienteId id = ClienteIdMother.random();
		when(repository.search(id)).thenReturn(Optional.empty());

		GetClienteByIdQuery query = new GetClienteByIdQuery(id.value());

		assertThrows(ResourceNotExist.class, () -> handler.handle(query));
	}
}
