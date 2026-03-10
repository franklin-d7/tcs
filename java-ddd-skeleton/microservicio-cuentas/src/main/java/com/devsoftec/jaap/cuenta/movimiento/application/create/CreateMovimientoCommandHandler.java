package com.devsoftec.jaap.cuenta.movimiento.application.create;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.command.CommandHandler;

@Service
public class CreateMovimientoCommandHandler implements CommandHandler<CreateMovimientoCommand> {

    private final MovimientoCreator creator;

    public CreateMovimientoCommandHandler(MovimientoCreator creator) {
        this.creator = creator;
    }

    @Override
    public void handle(CreateMovimientoCommand command) {
        creator.create(command.numeroCuenta(), command.valor());
    }
}
