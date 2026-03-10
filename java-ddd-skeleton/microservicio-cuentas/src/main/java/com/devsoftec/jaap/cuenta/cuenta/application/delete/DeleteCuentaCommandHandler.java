package com.devsoftec.jaap.cuenta.cuenta.application.delete;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;

@Service
public final class DeleteCuentaCommandHandler implements CommandHandler<DeleteCuentaCommand> {

    private final CuentaDeleter deleter;

    public DeleteCuentaCommandHandler(CuentaDeleter deleter) {
        this.deleter = deleter;
    }

    @Override
    public void handle(DeleteCuentaCommand command) {
        deleter.delete(command.numeroCuenta());
    }
}
