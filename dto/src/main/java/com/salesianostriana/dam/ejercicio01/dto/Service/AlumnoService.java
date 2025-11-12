package com.salesianostriana.dam.ejercicio01.dto.Service;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.AlumnoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Alumno;
import com.salesianostriana.dam.ejercicio01.dto.Repository.AlumnoRepository;
import com.salesianostriana.dam.ejercicio01.dto.mapper.AlumnoMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class AlumnoService {

    private final AlumnoRepository ar;
    private final AlumnoMapper am;

    public AlumnoDTO findById(Long id) {
        return ar.findById(id)
                .map(am::toDto)
                .orElseThrow(() -> new EntityNotFoundException("User not found"));

    }

    public AlumnoDTO create(AlumnoDTO dto) {
        Alumno a = am.toEntity(dto);
        return am.toDto(ar.save(a));
    }

    public List<AlumnoDTO> findAll() {
        return am.toDtoList(ar.findAll());
    }


}
