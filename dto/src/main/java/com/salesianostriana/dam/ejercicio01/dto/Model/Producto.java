package com.salesianostriana.dam.ejercicio01.dto.Model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Producto {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String desc;
    private float pvp;
    private List<String> imagenes;
    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;


}
