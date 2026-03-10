package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.cliente.shared.domain.MotherCreator;

/**
 * Object Mother para ClienteName.
 */
public final class ClienteNameMother {

    public static ClienteName create(String value) {
        return new ClienteName(value);
    }

    public static ClienteName random() {
        return create(MotherCreator.random().name().fullName());
    }
}
