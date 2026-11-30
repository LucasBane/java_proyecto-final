package com.techlab.tienda.repository;

import java.util.List;
import java.math.BigDecimal;

import com.techlab.tienda.model.Producto;
import com.techlab.tienda.dto.ProductoConCategoria;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

// Es una interfaz vacia. Al extender JpaRepository hereda los métodos para consultar, guardar y eliminar productos.
public interface ProductoRepository extends JpaRepository<Producto, Integer> {

    // Metodos derivados
    List<Producto> findByStockLessThan(int stock);

    List<Producto> findByNombreContainingIgnoreCase(String texto);

    List<Producto> findByPrecioBetween(BigDecimal min, BigDecimal max);

    List<Producto> findAllByOrderByPrecioDesc();

    List<Producto> findByCategoriaNombre(String nombre);

    List<Producto> findByCategoriaId(int categoriaId);

    boolean existsByNombreIgnoreCase(String nombre);

    // La consulta de @Query esta escrita en JPQL (Java Persistence Query Language)
    @Query("SELECT SUM(p.precio * p.stock) FROM Producto p")
    BigDecimal calcularValorInventario();

    // En JPQL, new construye un objeto del DTO por cada fila.
    @Query("SELECT new com.techlab.tienda.dto.ProductoConCategoria(p.id, p.nombre, p.precio, p.stock, c.nombre) "+ "FROM Producto p JOIN p.categoria c")
    List<ProductoConCategoria> listarConCategoria();
}
