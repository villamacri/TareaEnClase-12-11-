package com.salesianostriana.dam.model;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Direccion {

private String tipoVia, linea1, linea2, cp, poblacion, provincia;

}
