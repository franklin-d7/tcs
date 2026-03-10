package com.devsoftec.jaap.shared.domain.bus.event;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Objects;
import java.util.UUID;

import com.devsoftec.jaap.shared.domain.Utils;

public abstract class DomainEvent {

	private String aggregateId;
	private String eventId;
	private String occurredOn;

	public DomainEvent(String aggregateId) {
		this.aggregateId = aggregateId;
		this.eventId = UUID.randomUUID().toString();
		this.occurredOn = Utils.dateToString(LocalDateTime.now());
	}

	public DomainEvent(String aggregateId, String eventId, String occurredOn) {
		this.aggregateId = aggregateId;
		this.eventId = eventId;
		this.occurredOn = occurredOn;
	}

	protected DomainEvent() {
	}

	public abstract String eventName();

	public abstract HashMap<String, Serializable> toPrimitives();

	public abstract DomainEvent fromPrimitives(
			String aggregateId,
			HashMap<String, Serializable> body,
			String eventId,
			String occurredOn);

	public String aggregateId() {
		return aggregateId;
	}

	public String eventId() {
		return eventId;
	}

	public String occurredOn() {
		return occurredOn;
	}

	/**
	 * Dos eventos de dominio son iguales si representan el mismo hecho:
	 * mismo agregado, mismo tipo de evento y mismos datos (primitivos).
	 * El eventId y occurredOn son metadatos de publicación, no afectan la
	 * identidad.
	 */
	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		DomainEvent that = (DomainEvent) o;
		return Objects.equals(aggregateId, that.aggregateId)
				&& Objects.equals(eventName(), that.eventName())
				&& Objects.equals(toPrimitives(), that.toPrimitives());
	}

	@Override
	public int hashCode() {
		return Objects.hash(aggregateId, eventName(), toPrimitives());
	}
}
