package com.devsoftec.jaap.shared.infrastructure;

import java.util.UUID;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.UuidGenerator;

@Service
public final class JavaUuidGenerator implements UuidGenerator {

	@Override
	public String generate() {
		return UUID.randomUUID().toString();
	}
}
