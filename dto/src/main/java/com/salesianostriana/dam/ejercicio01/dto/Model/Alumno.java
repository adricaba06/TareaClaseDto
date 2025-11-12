package com.salesianostriana.dam.ejercicio01.dto.Model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Alumno {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellidos1;
    private String apellido2;
    private String telefono;
    private String email;

    @ManyToOne
    @JoinColumn(name = "direccion_id")
    private Direccion direccion;

    @ManyToOne
    @JoinColumn(name = "curso_id")
    private Curso curso;


    private LocalDateTime createdAt;
}
