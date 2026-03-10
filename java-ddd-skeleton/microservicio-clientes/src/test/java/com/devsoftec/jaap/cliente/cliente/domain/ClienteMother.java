package com.devsoftec.jaap.cliente.cliente.domain;

import com.devsoftec.jaap.cliente.cliente.application.create.CreateClienteCommand;
import com.devsoftec.jaap.cliente.shared.domain.MotherCreator;

/**
 * Object Mother para la entidad Cliente.
 * Permite construir instancias de Cliente listas para usar en los tests.
 */
public final class ClienteMother {

	public static Cliente create(
			ClienteId id,
			ClienteName nombre,
			ClienteGenero genero,
			ClienteEdad edad,
			ClienteDireccion direccion,
			ClienteTelefono telefono,
			ClienteContrasena contrasena,
			ClienteEstado estado) {
		return new Cliente(id, nombre, genero, edad, direccion, telefono, contrasena, estado);
	}

	/**
	 * Crea un Cliente a partir de los datos de un CreateClienteCommand.
	 * Útil para verificar que el handler guardó correctamente la entidad.
	 */
	public static Cliente fromCommand(CreateClienteCommand command) {
		return create(
				new ClienteId(command.id()),
				new ClienteName(command.nombre()),
				new ClienteGenero(command.genero()),
				new ClienteEdad(command.edad()),
				new ClienteDireccion(command.direccion()),
				new ClienteTelefono(command.telefono()),
				new ClienteContrasena(command.contrasena()),
				new ClienteEstado(command.estado()));
	}

	/** Crea un Cliente con datos aleatorios. */
	public static Cliente random() {
		return create(
				ClienteIdMother.random(),
				ClienteNameMother.random(),
				new ClienteGenero(MotherCreator.random().options().option("M", "F")),
				new ClienteEdad(MotherCreator.random().number().numberBetween(18, 90)),
				new ClienteDireccion(MotherCreator.random().address().streetAddress()),
				new ClienteTelefono(MotherCreator.random().phoneNumber().phoneNumber()),
				new ClienteContrasena(MotherCreator.random().internet().password()),
				new ClienteEstado(true));
	}
}
