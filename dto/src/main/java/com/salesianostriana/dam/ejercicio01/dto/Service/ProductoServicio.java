package com.salesianostriana.dam.ejercicio01.dto.Service;

import com.salesianostriana.dam.ejercicio01.dto.Dtos.ProductoDTO;
import com.salesianostriana.dam.ejercicio01.dto.Model.Producto;
import com.salesianostriana.dam.ejercicio01.dto.Repository.ProductoRepository;
import com.salesianostriana.dam.ejercicio01.dto.mapper.ProductoMapper;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoServicio {

    private final ProductoRepository productoRepository;
    private final ProductoMapper productoMapper;

    public ProductoDTO findById(Long id) {
        return productoRepository.findById(id)
                .map(productoMapper::toDto)
                .orElseThrow(() -> new EntityNotFoundException("Producto no encontrado"));
    }

    public ProductoDTO create(ProductoDTO dto) {
        Producto producto = productoMapper.toEntity(dto);
        return productoMapper.toDto(productoRepository.save(producto));
    }

    public List<ProductoDTO> findAll() {
        return productoMapper.toDtoList(productoRepository.findAll());
    }


}
