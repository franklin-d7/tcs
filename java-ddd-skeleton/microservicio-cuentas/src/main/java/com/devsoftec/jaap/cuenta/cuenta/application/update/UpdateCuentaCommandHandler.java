package com.devsoftec.jaap.cuenta.cuenta.application.update;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;

@Service
public final class UpdateCuentaCommandHandler implements CommandHandler<UpdateCuentaCommand> {

    private final CuentaUpdater updater;

    public UpdateCuentaCommandHandler(CuentaUpdater updater) {
        this.updater = updater;
    }

    @Override
    public void handle(UpdateCuentaCommand command) {
        updater.update(
                command.numeroCuenta(),
                command.tipoCuenta(),
                command.saldoInicial(),
                command.estado(),
                command.clienteId());
    }
}
