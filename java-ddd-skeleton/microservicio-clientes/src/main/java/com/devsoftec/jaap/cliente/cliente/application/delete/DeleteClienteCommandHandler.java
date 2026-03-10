package com.devsoftec.jaap.cliente.cliente.application.delete;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;

@Service
public final class DeleteClienteCommandHandler implements CommandHandler<DeleteClienteCommand> {

	private final ClienteDeleter deleter;

	public DeleteClienteCommandHandler(ClienteDeleter deleter) {
		this.deleter = deleter;
	}

	@Override
	public void handle(DeleteClienteCommand command) {
		deleter.delete(new ClienteId(command.id()));
	}
}
