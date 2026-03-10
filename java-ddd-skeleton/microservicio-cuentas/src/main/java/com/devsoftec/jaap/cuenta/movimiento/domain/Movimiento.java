package com.devsoftec.jaap.cuenta.movimiento.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public final class Movimiento {

	private String id;
	private LocalDateTime fecha;
	private String tipoMovimiento;
	private BigDecimal valor;
	private BigDecimal saldo;
	private String numeroCuenta;

	public Movimiento() {
	}

	public Movimiento(String id, LocalDateTime fecha, String tipoMovimiento,
			BigDecimal valor, BigDecimal saldo, String numeroCuenta) {
		this.id = id;
		this.fecha = fecha;
		this.tipoMovimiento = tipoMovimiento;
		this.valor = valor;
		this.saldo = saldo;
		this.numeroCuenta = numeroCuenta;
	}

	public String id() {
		return id;
	}

	public LocalDateTime fecha() {
		return fecha;
	}

	public String tipoMovimiento() {
		return tipoMovimiento;
	}

	public BigDecimal valor() {
		return valor;
	}

	public BigDecimal saldo() {
		return saldo;
	}

	public String numeroCuenta() {
		return numeroCuenta;
	}
}
