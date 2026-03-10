package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class ClienteContrasena extends StringValueObject {

    public ClienteContrasena() {
        super(null);
    }

    public ClienteContrasena(String value) {
        super(value);
    }
}
