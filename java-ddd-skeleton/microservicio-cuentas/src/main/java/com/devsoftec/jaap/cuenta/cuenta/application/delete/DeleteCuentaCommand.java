package com.devsoftec.jaap.cuenta.cuenta.application.delete;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

public record DeleteCuentaCommand(String numeroCuenta) implements Command {
}
