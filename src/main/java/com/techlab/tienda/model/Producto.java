package com.techlab.tienda.model;

import java.math.BigDecimal;

import lombok.NoArgsConstructor;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@NoArgsConstructor

@Entity
public class Producto {

    // Atributos
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String nombre;
    private BigDecimal precio;
    private int stock;

    @ManyToOne
    @JoinColumn(name = "categoria_id")
    private Categoria categoria;


    // Constructores
    public Producto(String nombre, BigDecimal precio, int stock, Categoria categoria){
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.categoria = categoria;
    }

    // El constructor vacio (proporcionado por lombok) es requerido por JPA para crear los objetos al leer la base

    // Getters & Setters
    public int getId(){ return this.id; }

    public void setId(int id){
        this.id = id;
    }

    public String getNombre(){
        return this.nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public BigDecimal getPrecio() {
        return precio;
    }
    public void setPrecio(BigDecimal precio) {
        this.precio = precio;
    }

    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }

    public Categoria getCategoria() {return categoria;}
    public void setCategoria(Categoria categoria) { this.categoria = categoria; }

    // Mostrar
    public void print(){
        System.out.println("# ID: " + id +
                "; Nombre: " + nombre +
                "; Precio: " + precio +
                "; Stock: " + stock +
                "; Categoria: " + ( (categoria != null) ? categoria.getNombre() : "sin categoría" ) );
    }

    @Override
    public String toString() {
        String nombreCategoria = (categoria != null) ? categoria.getNombre() : "sin categoría";
        return "ID: " + id +
                ", " + nombre +
                ", $" + precio +
                ", Stock: " + stock +
                ", Categoria: " + categoria;
    }
}

