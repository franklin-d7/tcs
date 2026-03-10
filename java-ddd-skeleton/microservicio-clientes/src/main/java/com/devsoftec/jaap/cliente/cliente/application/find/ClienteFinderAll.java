package com.devsoftec.jaap.cliente.cliente.application.find;

import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteRepository;

@Service
public final class ClienteFinderAll {

	private final ClienteRepository repository;

	public ClienteFinderAll(ClienteRepository repository) {
		this.repository = repository;
	}

	public ClientesResponse find() {
		return ClientesResponse.fromList(repository.findAll());
	}
}
