package com.devsoftec.jaap.cliente.cliente.domain;

import java.util.Objects;

import com.devsoftec.jaap.shared.domain.AggregateRoot;
import com.devsoftec.jaap.cliente.cliente.domain.events.ClienteCreatedDomainEvent;

public final class Cliente extends AggregateRoot {

	private ClienteId id;
	private ClienteName nombre;
	private ClienteGenero genero;
	private ClienteEdad edad;
	private ClienteDireccion direccion;
	private ClienteTelefono telefono;
	private ClienteContrasena contrasena;
	private ClienteEstado estado;

	public Cliente(ClienteId id, ClienteName nombre, ClienteGenero genero, ClienteEdad edad,
			ClienteDireccion direccion, ClienteTelefono telefono, ClienteContrasena contrasena,
			ClienteEstado estado) {
		this.id = id;
		this.nombre = nombre;
		this.genero = genero;
		this.edad = edad;
		this.direccion = direccion;
		this.telefono = telefono;
		this.contrasena = contrasena;
		this.estado = estado;
	}

	public Cliente() {
	}

	public ClienteId id() {
		return id;
	}

	public ClienteName nombre() {
		return nombre;
	}

	public ClienteGenero genero() {
		return genero;
	}

	public ClienteEdad edad() {
		return edad;
	}

	public ClienteDireccion direccion() {
		return direccion;
	}

	public ClienteTelefono telefono() {
		return telefono;
	}

	public ClienteContrasena contrasena() {
		return contrasena;
	}

	public ClienteEstado estado() {
		return estado;
	}

	public static Cliente create(ClienteId id, ClienteName nombre, ClienteGenero genero, ClienteEdad edad,
			ClienteDireccion direccion, ClienteTelefono telefono, ClienteContrasena contrasena,
			ClienteEstado estado) {
		Cliente cliente = new Cliente(id, nombre, genero, edad, direccion, telefono, contrasena, estado);
		cliente.record(new ClienteCreatedDomainEvent(id.value(), nombre.value()));
		return cliente;
	}

	public void update(ClienteName nombre, ClienteGenero genero, ClienteEdad edad,
			ClienteDireccion direccion, ClienteTelefono telefono, ClienteContrasena contrasena,
			ClienteEstado estado) {
		this.nombre = nombre;
		this.genero = genero;
		this.edad = edad;
		this.direccion = direccion;
		this.telefono = telefono;
		this.contrasena = contrasena;
		this.estado = estado;
	}

	@Override
	public boolean equals(Object o) {
		if (o == null || getClass() != o.getClass())
			return false;
		Cliente c = (Cliente) o;
		return Objects.equals(id, c.id);
	}

	@Override
	public int hashCode() {
		return Objects.hashCode(id);
	}
}
