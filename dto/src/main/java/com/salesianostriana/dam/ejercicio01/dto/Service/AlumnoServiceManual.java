package com.salesianostriana.dam.ejercicio01.dto.Service;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.AlumnoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Alumno;
import com.salesianostriana.dam.ejercicio01.dto.Repository.AlumnoRepository;
import com.salesianostriana.dam.ejercicio01.dto.mapper.AlumnoMapperManual;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AlumnoServiceManual {

    private final AlumnoRepository ar;

    public AlumnoDTO findById(Long id){
        return ar.findById(id)
                .map(AlumnoMapperManual::toDto)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));


    }

    public AlumnoDTO create(AlumnoDTO dto){
        Alumno alumno = AlumnoMapperManual.toEntity(dto);
        Alumno saved = ar.save(alumno);
        return AlumnoMapperManual.toDto(saved);
    }

}
