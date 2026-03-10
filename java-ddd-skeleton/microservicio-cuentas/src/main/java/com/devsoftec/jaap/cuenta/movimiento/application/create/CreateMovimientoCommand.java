package com.devsoftec.jaap.cuenta.movimiento.application.create;

import java.math.BigDecimal;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

public record CreateMovimientoCommand(String numeroCuenta, BigDecimal valor) implements Command {
}
