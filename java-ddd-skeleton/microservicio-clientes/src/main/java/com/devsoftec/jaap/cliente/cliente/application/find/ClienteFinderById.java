package com.devsoftec.jaap.cliente.cliente.application.find;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteRepository;

@Service
public final class ClienteFinderById {

	private final ClienteRepository repository;

	public ClienteFinderById(ClienteRepository repository) {
		this.repository = repository;
	}

	public ClienteResponse find(ClienteId id) {
		return repository.search(id)
				.map(ClienteResponse::fromCliente)
				.orElseThrow(() -> new ResourceNotExist("cliente", id.value()));
	}
}
