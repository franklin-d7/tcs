package com.devsoftec.jaap.cuenta.cuenta.domain;

import com.devsoftec.jaap.shared.domain.ValueObjects.StringValueObject;

public final class CuentaName extends StringValueObject {

	public CuentaName() {
		super(null);
	}

	public CuentaName(String value) {
		super(value);
	}
}
