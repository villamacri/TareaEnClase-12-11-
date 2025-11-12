package com.salesianostriana.dam.model;

import lombok.experimental.UtilityClass;

@UtilityClass
public class AlumnoMapper {
    public AlumnoDTO toDTO(Alumno alumno){
        if(alumno==null) return null;

        return new AlumnoDTO(
                alumno.getNombre(),
                alumno.getApellido1(),
                alumno.getApellido2(),
                alumno.getTelefono(),
                alumno.getEmail(),
                alumno.getDireccion(),
                alumno.getCurso()
        );
    }
    public Alumno toEntity(AlumnoDTO dto){
        if(dto == null) return null;

        return Alumno.builder()
                .nombre(dto.nombre())
                .apellido1(dto.apellido1())
                .apellido2(dto.apellido2())
                .telefono(dto.telefono())
                .email(dto.email())
                .direccion(dto.direccion())
                .curso(dto.curso())
                .build();
    }
}
