package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class ClienteGenero extends StringValueObject {

    public ClienteGenero() {
        super(null);
    }

    public ClienteGenero(String value) {
        super(value);
    }
}
