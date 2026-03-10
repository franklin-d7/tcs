package com.devsoftec.jaap.cliente.cliente.domain.events;

import java.io.Serializable;
import java.util.HashMap;

import com.devsoftec.jaap.shared.domain.bus.event.DomainEvent;

public final class ClienteCreatedDomainEvent extends DomainEvent {

private final String nombre;

public ClienteCreatedDomainEvent() {
super(null);
this.nombre = "";
}

public ClienteCreatedDomainEvent(String aggregateId, String nombre) {
super(aggregateId);
this.nombre = nombre;
}

public ClienteCreatedDomainEvent(String aggregateId, String eventId, String occurredOn, String nombre) {
super(aggregateId, eventId, occurredOn);
this.nombre = nombre;
}

@Override
public String eventName() {
return "cliente.created";
}

@Override
public HashMap<String, Serializable> toPrimitives() {
return new HashMap<String, Serializable>() {
{
put("nombre", nombre);
}
};
}

@Override
public DomainEvent fromPrimitives(String aggregateId, HashMap<String, Serializable> body, String eventId,
String occurredOn) {
return new ClienteCreatedDomainEvent(aggregateId, eventId, occurredOn, (String) body.get("nombre"));
}
}
