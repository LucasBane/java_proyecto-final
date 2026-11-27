package com.techlab.tienda.repository;

import java.util.List;

import com.techlab.tienda.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

// Es una interfaz vacia. Al extender JpaRepository hereda los métodos para consultar, guardar y eliminar productos.
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    List<Producto> findByStockLessThan(int stock);

    List<Producto> findByNombreContainingIgnoreCase(String texto);

}
