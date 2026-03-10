package com.devsoftec.jaap.cuenta.cuenta.infrastructure.controller;

import java.math.BigDecimal;

public record RequestCuenta(
                String numeroCuenta,
                String tipoCuenta,
                BigDecimal saldoInicial,
                Boolean estado,
                String clienteId) {
}
