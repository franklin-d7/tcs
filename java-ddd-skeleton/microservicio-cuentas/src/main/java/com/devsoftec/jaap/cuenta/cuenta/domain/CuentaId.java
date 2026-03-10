package com.devsoftec.jaap.cuenta.cuenta.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class CuentaId extends StringValueObject {

	public CuentaId(String value) {
		super(value);
	}

	public CuentaId() {
		super(null);
	}
}
