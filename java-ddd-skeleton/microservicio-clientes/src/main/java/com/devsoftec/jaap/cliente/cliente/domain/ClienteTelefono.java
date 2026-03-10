package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class ClienteTelefono extends StringValueObject {

    public ClienteTelefono() {
        super(null);
    }

    public ClienteTelefono(String value) {
        super(value);
    }
}
