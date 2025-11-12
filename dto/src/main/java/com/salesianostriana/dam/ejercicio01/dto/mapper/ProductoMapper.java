package com.salesianostriana.dam.ejercicio01.dto.mapper;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.ProductoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Producto;
import org.mapstruct.InheritInverseConfiguration;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductoMapper {

    @Mapping(target = "imagen", expression = "java(getFirstImage(producto.getImagenes()))")
    @Mapping(target = "categoria", source = "categoria.nombre")
    ProductoDTO toDto(Producto producto);

    @InheritInverseConfiguration
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "imagenes", expression = "java(toImageList(dto.getImagen()))")
    @Mapping(target = "categoria", expression = "java(toCategoria(dto.getCategoria()))")
    Producto toEntity(ProductoDTO dto);

    List<ProductoDTO> toDtoList(List<Producto> all);
}
