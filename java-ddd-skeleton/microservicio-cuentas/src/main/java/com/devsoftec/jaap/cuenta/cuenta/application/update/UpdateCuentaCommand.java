package com.devsoftec.jaap.cuenta.cuenta.application.update;

import java.math.BigDecimal;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

public record UpdateCuentaCommand(
                String numeroCuenta,
                String tipoCuenta,
                BigDecimal saldoInicial,
                Boolean estado,
                String clienteId) implements Command {
}
