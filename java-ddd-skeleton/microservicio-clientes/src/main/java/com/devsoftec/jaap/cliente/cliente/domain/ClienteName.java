package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class ClienteName extends StringValueObject {

	public ClienteName() {
		super(null);
	}

	public ClienteName(String value) {
		super(value);
	}
}
