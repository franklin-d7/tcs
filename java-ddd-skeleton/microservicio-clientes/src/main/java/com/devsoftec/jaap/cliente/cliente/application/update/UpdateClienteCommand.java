package com.devsoftec.jaap.cliente.cliente.application.update;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

public record UpdateClienteCommand(
                String id,
                String nombre,
                String genero,
                Integer edad,
                String direccion,
                String telefono,
                String contrasena,
                Boolean estado) implements Command {
}
