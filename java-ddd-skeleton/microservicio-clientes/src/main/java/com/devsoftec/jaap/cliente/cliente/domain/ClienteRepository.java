package com.devsoftec.jaap.cliente.cliente.domain;

import java.util.List;
import java.util.Optional;

import com.devsoftec.jaap.shared.domain.Repository;

public interface ClienteRepository extends Repository {
	void save(Cliente cliente);

	Optional<Cliente> search(ClienteId id);

	List<Cliente> findAll();

	void delete(ClienteId id);

	boolean uniqueField(String fieldName, String value);
}
