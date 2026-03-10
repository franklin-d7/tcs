package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.Identifier;

public final class ClienteId extends Identifier {

	public ClienteId(String value) {
		super(value);
	}

	public ClienteId() {
		super(null);
	}
}
