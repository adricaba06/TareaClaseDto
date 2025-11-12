package com.salesianostriana.dam.ejercicio01.dto.Repository;

import com.salesianostriana.dam.ejercicio01.dto.Model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Long> {
}
