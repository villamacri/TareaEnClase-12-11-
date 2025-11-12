package com.salesianostriana.dam.apartado2.model;

import java.util.List;

public record ProductoDTO(String nombre, float desc, float pvp, List<String>imagenes, Categoria categoria) {
}
