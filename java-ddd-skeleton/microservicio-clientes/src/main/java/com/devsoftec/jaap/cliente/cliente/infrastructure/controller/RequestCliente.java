package com.devsoftec.jaap.cliente.cliente.infrastructure.controller;

public record RequestCliente(
        String id,
        String nombre,
        String genero,
        Integer edad,
        String direccion,
        String telefono,
        String contrasena,
        Boolean estado) {
}
