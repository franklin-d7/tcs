package com.devsoftec.jaap.cliente.cliente.application.create;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;
import com.devsoftec.jaap.cliente.cliente.domain.*;

@Service
public final class CreateClienteCommandHandler implements CommandHandler<CreateClienteCommand> {

	private final ClienteCreator creator;

	public CreateClienteCommandHandler(ClienteCreator creator) {
		this.creator = creator;
	}

	@Override
	public void handle(CreateClienteCommand command) {
		creator.create(
				new ClienteId(command.id()),
				new ClienteName(command.nombre()),
				new ClienteGenero(command.genero()),
				new ClienteEdad(command.edad()),
				new ClienteDireccion(command.direccion()),
				new ClienteTelefono(command.telefono()),
				new ClienteContrasena(command.contrasena()),
				new ClienteEstado(command.estado()));
	}
}
