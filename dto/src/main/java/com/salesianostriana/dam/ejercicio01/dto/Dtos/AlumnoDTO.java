package com.salesianostriana.dam.ejercicio01.dto.Dtos;

import com.salesianostriana.dam.ejercicio01.dto.Model.Curso;
import com.salesianostriana.dam.ejercicio01.dto.Model.Direccion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AlumnoDTO {

    private String nombre;
    private String apellidos1;
    private String email;
    private Curso curso;
    private Direccion direccion;

}
