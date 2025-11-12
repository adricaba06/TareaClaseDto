package com.salesianostriana.dam.ejercicio01.dto.mapper;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.AlumnoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Alumno;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface AlumnoMapper {

    @Mapping(source = "nombre", target = "nombre")
    @Mapping(source = "apellidos1", target = "apellidos1")
    @Mapping(source = "email", target = "email")
    @Mapping(source = "curso", target = "curso")
    @Mapping(source = "direccion", target = "direccion")
    AlumnoDTO toDto(Alumno alumno);

    @InheritInverseConfiguration
    Alumno toEntity(AlumnoDTO dto);

    List<AlumnoDTO> toDtoList(List<Alumno> all);
}