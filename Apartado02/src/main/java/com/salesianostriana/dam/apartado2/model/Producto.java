package com.salesianostriana.dam.apartado2.model;

import lombok.*;

import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {
    private String nombre;
    private float desc, pvp;
    private List<String> imagenes;
    private Categoria categoria;
}
