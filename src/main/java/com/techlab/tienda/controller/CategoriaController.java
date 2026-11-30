package com.techlab.tienda.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;

// import org.springframework.web.bind.annotation.CrossOrigin;

import com.techlab.tienda.service.ProductoService;
import com.techlab.tienda.model.Producto;

import com.techlab.tienda.service.CategoriaService;
import com.techlab.tienda.model.Categoria;

// Responde a toda las peticiones http
@RestController
@RequestMapping ("/categorias") // prefijo común para todas las rutas de este controlador
// @CrossOrigin(origins = "http://127.0.0.1:") // No se utiliza dado a que no se emplea un front-end hasta el momento
public class CategoriaController{

    private final CategoriaService categoriaService;
    private final ProductoService productoService;

    // Inyeccion por constructor. Con un único constructor
    public CategoriaController(CategoriaService categoriaService, ProductoService productoService){
        this.categoriaService = categoriaService;
        this.productoService = productoService;
    }

    // GET /categorias -> devuelve la lista de categorias ([[id, nombre], ...])
    @GetMapping
    public ResponseEntity<List<Categoria>> listarTodas() {
        return ResponseEntity.ok(categoriaService.listarTodas()); // 200
    }

    // GET /categoria/{id}/productos
    @GetMapping("/{id}/productos")
    public ResponseEntity<List<Producto>> listarProductos(@PathVariable int id){
        return ResponseEntity.ok(productoService.listarPorCategoriaId(id)); // 200
    }
}
