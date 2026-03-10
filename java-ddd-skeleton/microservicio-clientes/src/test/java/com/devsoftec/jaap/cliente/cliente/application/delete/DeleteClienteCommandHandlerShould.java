package com.devsoftec.jaap.cliente.cliente.application.delete;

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
 * Tests unitarios del handler de eliminación de clientes.
 *
 * Verifica que:
 * - Elimina correctamente un cliente existente
 * - Lanza ResourceNotExist cuando el cliente no existe
 */
class DeleteClienteCommandHandlerShould extends ClienteModuleUnitTestCase {

	private DeleteClienteCommandHandler handler;

	@BeforeEach
	protected void setUp() {
		super.setUp();
		handler = new DeleteClienteCommandHandler(new ClienteDeleter(repository));
	}

	@Test
	void delete_an_existing_cliente() {
		Cliente cliente = ClienteMother.random();
		ClienteId id = cliente.id();
		when(repository.search(id)).thenReturn(Optional.of(cliente));

		DeleteClienteCommand command = new DeleteClienteCommand(id.value());
		handler.handle(command);

		shouldHaveDeleted(id);
	}

	@Test
	void throw_exception_when_cliente_not_found() {
		ClienteId id = ClienteIdMother.random();
		when(repository.search(id)).thenReturn(Optional.empty());

		DeleteClienteCommand command = new DeleteClienteCommand(id.value());

		assertThrows(ResourceNotExist.class, () -> handler.handle(command));
	}
}
