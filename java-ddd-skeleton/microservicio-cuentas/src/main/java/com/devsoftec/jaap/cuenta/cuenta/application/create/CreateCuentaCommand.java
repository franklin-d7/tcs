package com.devsoftec.jaap.cuenta.cuenta.application.create;

import com.devsoftec.jaap.shared.domain.bus.command.Command;

import java.math.BigDecimal;

public record CreateCuentaCommand(
                String numeroCuenta,
                String tipoCuenta,
                BigDecimal saldoInicial,
                Boolean estado,
                String clienteId) implements Command {
}
