package com.devsoftec.jaap.cliente.cliente.application.create;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

public record CreateClienteCommand(
                String id,
                String nombre,
                String genero,
                Integer edad,
                String direccion,
                String telefono,
                String contrasena,
                Boolean estado) implements Command {
}
