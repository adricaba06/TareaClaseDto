package com.salesianostriana.dam.ejercicio01.dto.Service;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.ProductoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Producto;
import com.salesianostriana.dam.ejercicio01.dto.Repository.ProductoRepository;
import com.salesianostriana.dam.ejercicio01.dto.mapper.ProductoMapperManual;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductoServicioManual {
    private final ProductoRepository productoRepository;

    public ProductoDTO findById(Long id) {
        return productoRepository.findById(id)
                .map(ProductoMapperManual::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
    }

    public ProductoDTO create(ProductoDTO dto) {
        Producto producto = ProductoMapperManual.toEntity(dto);
        Producto saved = productoRepository.save(producto);
        return ProductoMapperManual.toDto(saved);
    }
}

