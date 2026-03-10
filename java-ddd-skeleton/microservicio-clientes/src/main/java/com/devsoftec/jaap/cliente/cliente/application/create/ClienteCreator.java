package com.devsoftec.jaap.cliente.cliente.application.create;

import com.devsoftec.jaap.shared.domain.ResourceAlreadyExists;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.shared.domain.bus.event.EventBus;
import com.devsoftec.jaap.cliente.cliente.domain.*;

@Service
public final class ClienteCreator {

	private final ClienteRepository repository;
	private final EventBus eventBus;

	public ClienteCreator(ClienteRepository repository, EventBus eventBus) {
		this.repository = repository;
		this.eventBus = eventBus;
	}

	public void create(ClienteId id, ClienteName nombre, ClienteGenero genero, ClienteEdad edad,
			ClienteDireccion direccion, ClienteTelefono telefono, ClienteContrasena contrasena,
			ClienteEstado estado) {
		repository
				.search(id)
				.ifPresent(c -> {
					throw new ResourceAlreadyExists("cliente", "id", id.value());
				});
		Cliente cliente = Cliente.create(id, nombre, genero, edad, direccion, telefono, contrasena, estado);
		repository.save(cliente);
		eventBus.publish(cliente.pullDomainEvents());
	}
}
