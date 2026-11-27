package com.techlab.tienda.util;

import java.util.InputMismatchException;
import java.util.Scanner;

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

    public static void validarPrecios(double precio){
        if (precio < 0){
            throw new IllegalArgumentException("El precio no puede ser negativo.");
        }
    }

    public static void validarStock(int stock){
        if (stock < 0){
            throw new StockInsuficienteException("El stock no puede ser negativo.");
        }
    }

    public static void validarCategoria(String categoria){
        if (categoria == null || categoria.isBlank()){
            throw new IllegalArgumentException("La categoria no puede estar vacía.");
        }
    }

    public static void validarProducto(Producto producto){
        validarNombre(producto.getNombre());
        validarPrecios(producto.getPrecio());
        validarStock(producto.getStock());
        validarCategoria(producto.getCategoria());
    }
}
