package com.devsoftec.jaap.cliente.cliente.application.update;

import com.devsoftec.jaap.shared.domain.ResourceNotExist;
import com.devsoftec.jaap.shared.domain.Service;
import com.devsoftec.jaap.cliente.cliente.domain.*;

@Service
public final class ClienteUpdater {

	private final ClienteRepository repository;

	public ClienteUpdater(ClienteRepository repository) {
		this.repository = repository;
	}

	public void update(ClienteId id, ClienteName nombre, ClienteGenero genero, ClienteEdad edad,
			ClienteDireccion direccion, ClienteTelefono telefono, ClienteContrasena contrasena,
			ClienteEstado estado) {
		Cliente cliente = repository.search(id)
				.orElseThrow(() -> new ResourceNotExist("cliente", id.value()));
		cliente.update(nombre, genero, edad, direccion, telefono, contrasena, estado);
		repository.save(cliente);
	}
}
