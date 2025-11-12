package com.salesianostriana.dam.ejercicio01.dto.Dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ProductoDTO {

    private String nombre;
    private float pvp;
    private String imagen;
    private String categoria;



}
