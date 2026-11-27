package com.techlab.tienda.exception;

// Excepcion personalizada, es arrojada cuando se busca un producto por ID y no se encuentra en la lista.
public class ProductoNoEncontradoException extends RuntimeException{
    public ProductoNoEncontradoException(String mensaje){
        super(mensaje);
    }
}
