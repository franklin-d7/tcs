package com.devsoftec.jaap.cliente.cliente.application.update;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;
import com.devsoftec.jaap.cliente.cliente.domain.*;

@Service
public final class UpdateClienteCommandHandler implements CommandHandler<UpdateClienteCommand> {

	private final ClienteUpdater updater;

	public UpdateClienteCommandHandler(ClienteUpdater updater) {
		this.updater = updater;
	}

	@Override
	public void handle(UpdateClienteCommand command) {
		updater.update(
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
