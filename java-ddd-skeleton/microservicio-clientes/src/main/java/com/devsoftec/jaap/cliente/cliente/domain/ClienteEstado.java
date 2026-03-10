package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.BooleanValueObject;

public final class ClienteEstado extends BooleanValueObject {

    public ClienteEstado() {
        super(null);
    }

    public ClienteEstado(Boolean value) {
        super(value);
    }
}
