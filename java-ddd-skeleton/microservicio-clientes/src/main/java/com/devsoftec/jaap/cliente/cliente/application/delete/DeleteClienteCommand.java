package com.devsoftec.jaap.cliente.cliente.application.delete;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

public record DeleteClienteCommand(String id) implements Command {
}
