package com.nicolas.inventariocrud_springboot.repository;

import com.nicolas.inventariocrud_springboot.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
    // Puedes agregar consultas personalizadas si necesitas
}
