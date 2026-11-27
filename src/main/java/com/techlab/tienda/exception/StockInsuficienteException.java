package com.techlab.tienda.exception;

// Excepcion personalizada, es arrojada cuando se intenta asignar un stock invalido.
public class StockInsuficienteException extends RuntimeException{
    public StockInsuficienteException (String mensaje){
        super(mensaje);
    }
}
