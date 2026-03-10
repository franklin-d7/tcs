package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class ClienteDireccion extends StringValueObject {

    public ClienteDireccion() {
        super(null);
    }

    public ClienteDireccion(String value) {
        super(value);
    }
}
