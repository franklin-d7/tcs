package com.devsoftec.jaap.cuenta.cuenta.domain;

import java.math.BigDecimal;
import java.util.Objects;

import com.devsoftec.jaap.shared.domain.AggregateRoot;
import com.devsoftec.jaap.cuenta.cuenta.domain.events.CuentaCreatedDomainEvent;

public final class Cuenta extends AggregateRoot {

	private String numeroCuenta;
	private String tipoCuenta;
	private BigDecimal saldoInicial;
	private Boolean estado;
	private String clienteId;

	public Cuenta(String numeroCuenta, String tipoCuenta, BigDecimal saldoInicial,
			Boolean estado, String clienteId) {
		this.numeroCuenta = numeroCuenta;
		this.tipoCuenta = tipoCuenta;
		this.saldoInicial = saldoInicial;
		this.estado = estado;
		this.clienteId = clienteId;
	}

	public Cuenta() {
	}

	public String numeroCuenta() {
		return numeroCuenta;
	}

	public String tipoCuenta() {
		return tipoCuenta;
	}

	public BigDecimal saldoInicial() {
		return saldoInicial;
	}

	public Boolean estado() {
		return estado;
	}

	public String clienteId() {
		return clienteId;
	}

	public static Cuenta create(String numeroCuenta, String tipoCuenta, BigDecimal saldoInicial,
			Boolean estado, String clienteId) {
		Cuenta cuenta = new Cuenta(numeroCuenta, tipoCuenta, saldoInicial, estado, clienteId);
		cuenta.record(new CuentaCreatedDomainEvent(numeroCuenta, tipoCuenta));
		return cuenta;
	}

	public void update(String tipoCuenta, BigDecimal saldoInicial, Boolean estado, String clienteId) {
		this.tipoCuenta = tipoCuenta;
		this.saldoInicial = saldoInicial;
		this.estado = estado;
		this.clienteId = clienteId;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		Cuenta c = (Cuenta) o;
		return Objects.equals(numeroCuenta, c.numeroCuenta);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(numeroCuenta);
	}
}
