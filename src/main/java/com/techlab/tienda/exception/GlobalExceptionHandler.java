package com.techlab.tienda.exception;

import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;

@RestControllerAdvice // Marca la clase como asesora de todos los controladores. Intercepta las excepciones que estos no capturan y devuelve la respuesta como JSON o texto.
public class GlobalExceptionHandler{

    // Si algún método lanza ProductoNoEncontradoException, se
    @ExceptionHandler(ProductoNoEncontradoException.class)
    public ResponseEntity<String> manejarNoEncontrado(ProductoNoEncontradoException e){
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());    // 404
    }

    @ExceptionHandler (StockInsuficienteExpception.class)
    public ResponseEntity<String> manejarStock(StockInsuficienteExpception e){
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
    }
}
