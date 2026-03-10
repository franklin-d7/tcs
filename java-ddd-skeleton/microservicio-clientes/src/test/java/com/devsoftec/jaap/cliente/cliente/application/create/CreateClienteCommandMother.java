package com.devsoftec.jaap.cliente.cliente.application.create;

import com.devsoftec.jaap.cliente.shared.domain.MotherCreator;
import com.devsoftec.jaap.cliente.shared.domain.UuidMother;

/**
 * Object Mother para CreateClienteCommand.
 */
public final class CreateClienteCommandMother {

    public static CreateClienteCommand create(
            String id,
            String nombre,
            String genero,
            Integer edad,
            String direccion,
            String telefono,
            String contrasena,
            Boolean estado) {
        return new CreateClienteCommand(id, nombre, genero, edad, direccion, telefono, contrasena, estado);
    }

    public static CreateClienteCommand random() {
        return create(
                UuidMother.generate(),
                MotherCreator.random().name().fullName(),
                MotherCreator.random().options().option("M", "F"),
                MotherCreator.random().number().numberBetween(18, 90),
                MotherCreator.random().address().streetAddress(),
                MotherCreator.random().phoneNumber().phoneNumber(),
                MotherCreator.random().internet().password(),
                true);
    }
}
