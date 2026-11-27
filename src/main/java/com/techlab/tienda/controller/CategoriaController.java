package com.techlab.tienda.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

import com.techlab.tienda.service.ProductoService;
import com.techlab.tienda.model.Producto;

// Responde a toda las peticiones http
@RestController
@RequestMapping ("/categorias") // prefijo común para todas las rutas de este controlador
public class CategoriaController{

    private final ProductoService productoService;

    // Inyeccion por constructor. Con un único constructor
    public CategoriaController(ProductoService productoService){
        this.productoService = productoService;
    }

    // GET /categoria/{id}/productos
    @GetMapping("/{id}/productos")
    public ResponseEntity<List<Producto>> listarProductos(@PathVariable int id){
        return ResponseEntity.ok(productoService.listarPorCategoriaId(id));
    }
}
