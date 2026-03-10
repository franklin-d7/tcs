package com.devsoftec.jaap.cuenta.cuenta.domain.events;

import java.io.Serializable;
import java.util.HashMap;

import com.devsoftec.jaap.shared.domain.bus.event.DomainEvent;

public final class CuentaCreatedDomainEvent extends DomainEvent {

	private final String tipoCuenta;

	public CuentaCreatedDomainEvent() {
		super(null);
		this.tipoCuenta = "";
	}

	public CuentaCreatedDomainEvent(String aggregateId, String tipoCuenta) {
		super(aggregateId);
		this.tipoCuenta = tipoCuenta;
	}

	public CuentaCreatedDomainEvent(String aggregateId, String eventId, String occurredOn, String tipoCuenta) {
		super(aggregateId, eventId, occurredOn);
		this.tipoCuenta = tipoCuenta;
	}

	@Override
	public String eventName() {
		return "cuenta.created";
	}

	@Override
	public HashMap<String, Serializable> toPrimitives() {
		return new HashMap<String, Serializable>() {
			{
				put("tipoCuenta", tipoCuenta);
			}
		};
	}

	@Override
	public DomainEvent fromPrimitives(String aggregateId, HashMap<String, Serializable> body, String eventId,
			String occurredOn) {
		return new CuentaCreatedDomainEvent(aggregateId, eventId, occurredOn, (String) body.get("tipoCuenta"));
	}

	public String tipoCuenta() {
		return tipoCuenta;
	}

}
