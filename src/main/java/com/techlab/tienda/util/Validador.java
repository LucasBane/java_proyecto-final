package com.techlab.tienda.util;

import java.math.BigDecimal;

import com.techlab.tienda.model.Producto;

import com.techlab.tienda.exception.StockInsuficienteException;

// Clase que integra todos los metodos de validacion. Asegura que los valores ingresados y/o procesados sean validos.
public class Validador {
    // Todos los metodos son estaticos, por lo que no se requiere crear una instancia de la clase.

    public static void validarNombre(String nombre){
        if (nombre == null || nombre.trim().isEmpty()){
            throw new IllegalArgumentException("El nombre no puede estar vacío.");
        }
    }

    public static void validarPrecios(BigDecimal precio){
        if (precio == null) {
            throw new IllegalArgumentException("El precio es obligatorio.");
        }
        // compareTo devuelve un número negativo si precio es menor que cero
        if (precio.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }

    public static void validarStock(int stock){
        if (stock < 0){
            throw new StockInsuficienteException("El stock no puede ser negativo.");
        }
    }

    public static void validarProducto(Producto producto){
        validarNombre(producto.getNombre());
        validarPrecios(producto.getPrecio());
        validarStock(producto.getStock());
        // validarCategoria(producto.getCategoria());
    }
}
