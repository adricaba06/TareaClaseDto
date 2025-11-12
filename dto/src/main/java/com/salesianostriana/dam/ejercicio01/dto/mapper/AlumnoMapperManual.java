package com.salesianostriana.dam.ejercicio01.dto.mapper;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.AlumnoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Alumno;
import lombok.experimental.UtilityClass;

@UtilityClass
public class AlumnoMapperManual {

    public AlumnoDTO toDto(Alumno alumno) {
        if (alumno == null) {
            return null;
        } else {
            return new AlumnoDTO(
                    alumno.getNombre(),
                    alumno.getApellidos1(),
                    alumno.getEmail(),
                    alumno.getCurso(),
                    alumno.getDireccion()
            );
        }
    }

    public Alumno toEntity(AlumnoDTO dto) {
        if (dto == null) {
            return null;
        } else {
            return Alumno.builder()
                    .nombre(dto.getNombre())
                    .apellidos1(dto.getApellidos1())
                    .email(dto.getEmail())
                    .curso(dto.getCurso())
                    .direccion(dto.getDireccion())
                    .build();
        }
    }




}
