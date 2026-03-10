package com.devsoftec.jaap.cliente.cliente.application.delete;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteId;
import com.devsoftec.jaap.cliente.cliente.domain.ClienteRepository;

@Service
public final class ClienteDeleter {

    private final ClienteRepository repository;

    public ClienteDeleter(ClienteRepository repository) {
        this.repository = repository;
    }

    public void delete(ClienteId id) {
        repository.search(id).orElseThrow(() -> new ResourceNotExist("cliente", id.value()));
        repository.delete(id);
    }
}
