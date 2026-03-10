package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.cliente.shared.domain.UuidMother;

/**
 * Object Mother para ClienteId.
 * Permite crear instancias de ClienteId de forma sencilla en los tests.
 */
public final class ClienteIdMother {

    public static ClienteId create(String value) {
        return new ClienteId(value);
    }

    public static ClienteId random() {
        return create(UuidMother.generate());
    }
}
