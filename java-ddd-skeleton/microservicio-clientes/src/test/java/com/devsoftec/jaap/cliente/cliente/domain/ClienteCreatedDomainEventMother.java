package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.cliente.cliente.domain.events.ClienteCreatedDomainEvent;

/**
 * Object Mother para ClienteCreatedDomainEvent.
 */
public final class ClienteCreatedDomainEventMother {

    public static ClienteCreatedDomainEvent create(ClienteId id, ClienteName nombre) {
        return new ClienteCreatedDomainEvent(id.value(), nombre.value());
    }

    public static ClienteCreatedDomainEvent fromCliente(Cliente cliente) {
        return create(cliente.id(), cliente.nombre());
    }

    public static ClienteCreatedDomainEvent random() {
        return create(ClienteIdMother.random(), ClienteNameMother.random());
    }
}
