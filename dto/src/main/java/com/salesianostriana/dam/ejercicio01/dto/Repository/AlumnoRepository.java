package com.salesianostriana.dam.ejercicio01.dto.Repository;

import com.salesianostriana.dam.ejercicio01.dto.Model.Alumno;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlumnoRepository extends JpaRepository<Alumno, Long> {
}
