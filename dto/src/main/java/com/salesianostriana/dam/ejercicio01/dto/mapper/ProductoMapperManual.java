package com.salesianostriana.dam.ejercicio01.dto.mapper;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.ProductoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Categoria;
import com.salesianostriana.dam.ejercicio01.dto.Model.Producto;
import lombok.experimental.UtilityClass;

import java.util.Collections;

@UtilityClass
public class ProductoMapperManual {

    public ProductoDTO toDto(Producto producto) {
        if (producto == null) return null;

        String imagen = (producto.getImagenes() != null && !producto.getImagenes().isEmpty())
                ? producto.getImagenes().get(0)
                : null;

        String categoria = (producto.getCategoria() != null)
                ? producto.getCategoria().getNombre()
                : null;

        return new ProductoDTO(
                producto.getNombre(),
                producto.getPvp(),
                imagen,
                categoria
        );
    }


    public Producto toEntity(ProductoDTO dto) {
        if (dto == null) return null;

        return Producto.builder()
                .nombre(dto.getNombre())
                .pvp(dto.getPvp())
                .imagenes(Collections.singletonList(dto.getImagen()))
                .categoria(new Categoria(null, dto.getCategoria()))
                .build();
    }

    }
