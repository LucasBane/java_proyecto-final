package com.techlab.tienda.dto;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;

// El resultado del SQL mezcla columnas de dos tablas en una sola fila y no coincide con ninguna entidad.
// Se necesita una clase que represente la respuesta: un DTO (Data Transfer Object), que solo transporta datos.

@AllArgsConstructor
@Getter

public class ProductoConCategoria {

    private int id;
    private String nombre;
    private BigDecimal precio;
    private int stock;
    private String categoria;

}
