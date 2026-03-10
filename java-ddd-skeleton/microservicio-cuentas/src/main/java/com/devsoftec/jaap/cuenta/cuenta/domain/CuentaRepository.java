package com.devsoftec.jaap.cuenta.cuenta.domain;

import java.util.List;
import java.util.Optional;

import com.devsoftec.jaap.shared.domain.Repository;

public interface CuentaRepository extends Repository {
	void save(Cuenta cuenta);

	Optional<Cuenta> search(CuentaId id);

	List<Cuenta> findAll();

	void delete(CuentaId id);

	boolean uniqueField(String fieldName, String value);
}
