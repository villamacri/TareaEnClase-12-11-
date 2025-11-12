package com.salesianostriana.dam.model;

import lombok.*;


@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {

    private String nombre, apellido1, apellido2, telefono, email;
    private Direccion direccion;
    private Curso curso;

}
