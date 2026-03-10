package com.devsoftec.jaap.cliente.cliente.application.update;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.atLeastOnce;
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
import com.devsoftec.jaap.cliente.shared.domain.MotherCreator;
import com.devsoftec.jaap.cliente.shared.domain.UuidMother;

/**
 * Tests unitarios del handler de actualización de clientes.
 *
 * Verifica que:
 * - Actualiza correctamente un cliente existente (se guarda en repositorio)
 * - Lanza ResourceNotExist cuando el cliente no existe
 */
class UpdateClienteCommandHandlerShould extends ClienteModuleUnitTestCase {

	private UpdateClienteCommandHandler handler;

	@BeforeEach
	protected void setUp() {
		super.setUp();
		handler = new UpdateClienteCommandHandler(new ClienteUpdater(repository));
	}

	@Test
	void update_an_existing_cliente() {
		Cliente cliente = ClienteMother.random();
		ClienteId id = cliente.id();
		when(repository.search(id)).thenReturn(Optional.of(cliente));

		UpdateClienteCommand command = new UpdateClienteCommand(
				id.value(),
				MotherCreator.random().name().fullName(),
				MotherCreator.random().options().option("M", "F"),
				MotherCreator.random().number().numberBetween(18, 90),
				MotherCreator.random().address().streetAddress(),
				MotherCreator.random().phoneNumber().phoneNumber(),
				MotherCreator.random().internet().password(),
				true);

		handler.handle(command);

		// Verifica que el repositorio recibió la llamada save con el cliente
		// actualizado
		verify(repository, atLeastOnce()).save(cliente);
	}

	@Test
	void throw_exception_when_cliente_not_found() {
		ClienteId id = ClienteIdMother.random();
		when(repository.search(id)).thenReturn(Optional.empty());

		UpdateClienteCommand command = new UpdateClienteCommand(
				id.value(),
				MotherCreator.random().name().fullName(),
				"M",
				25,
				MotherCreator.random().address().streetAddress(),
				MotherCreator.random().phoneNumber().phoneNumber(),
				MotherCreator.random().internet().password(),
				true);

		assertThrows(ResourceNotExist.class, () -> handler.handle(command));
	}
}
