package com.devsoftec.jaap.cuenta.cuenta.application.create;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;

@Service
public final class CreateCuentaCommandHandler implements CommandHandler<CreateCuentaCommand> {

	private final CuentaCreator creator;

	public CreateCuentaCommandHandler(CuentaCreator creator) {
		this.creator = creator;
	}

	@Override
	public void handle(CreateCuentaCommand command) {
		creator.create(
				command.numeroCuenta(),
				command.tipoCuenta(),
				command.saldoInicial(),
				command.estado(),
				command.clienteId());
	}
}
