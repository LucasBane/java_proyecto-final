package com.techlab.tienda.controller;

import java.util.List;
import java.math.BigDecimal;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;

// import org.springframework.web.bind.annotation.CrossOrigin;

import com.techlab.tienda.dto.ProductoConCategoria;
import com.techlab.tienda.service.ProductoService;
import com.techlab.tienda.model.Producto;

// Responde a toda las peticiones http
@RestController
@RequestMapping ("/productos") // prefijo común para todas las rutas de este controlador
// @CrossOrigin(origins = "http://127.0.0.1:") // No se utiliza dado a que no se emplea un front-end hasta el momento
public class ProductoController {

    private final ProductoService productoService;

    // Inyeccion por constructor. Con un único constructor
    public ProductoController(ProductoService productoService){
        this.productoService = productoService;
    }
    // TODO: PATCH (cambiar solo un campo de un producto) Y Obtener por: atributo y valor
    // GET /productos -> devuelve la lista de productos
    @GetMapping
    public ResponseEntity<List<Producto>> listar(){
        return ResponseEntity.ok(productoService.listarTodos()); // 200
    }

    // GET /productos/{id} -> devuelve un unico producto
    @GetMapping("/{id}")
    public ResponseEntity<Producto> obtener(@PathVariable int id){
        return ResponseEntity.ok(productoService.obtenerPorId(id)); // siempre responde 200
    }

    // BUSCA PRODUCTOS POR CATEGORIA - GET /productos/categoria/*
    @GetMapping("/categoria/{categoria}")
    public ResponseEntity<List<Producto>> listarPorCategoria(@PathVariable String categoria) {
        return ResponseEntity.ok(productoService.listarPorCategoria(categoria)); // 200
    }

    // POST /productos -> @RequestBody convierte el JSON del cuerpo en un producto.
    @PostMapping
    public ResponseEntity<Producto> crear(@RequestBody Producto p){
        Producto nuevo = productoService.guardar(p);
        return ResponseEntity.status(HttpStatus.CREATED).body(nuevo); // 201
    }

    @PutMapping("/{id}") // PUT /productos/{id} -> actualiza un producto existente
    public ResponseEntity<Producto> actualizar(@PathVariable int id, @RequestBody Producto datos){
        return ResponseEntity.ok(productoService.actualizar(id, datos)); // 200
    }

    @DeleteMapping("/{id}") // DELETE /productos/{id} -> elimina un producto existente
    public ResponseEntity<Void> eliminar(@PathVariable int id){
        productoService.eliminar(id);
        return ResponseEntity.noContent().build(); // 204
    }

    // STOCK BAJO - GET /productos/stock-bajo
    @GetMapping("/stock-bajo")
    public ResponseEntity<List<Producto>> stockBajo() {
        return ResponseEntity.ok(productoService.listarStockBajo());  // 200
    }

    // BUSCAR POR NOMBRE - GET /productos?nombre=
    @GetMapping(params = "nombre")
    public ResponseEntity<List<Producto>> buscarPorNombre(@RequestParam String nombre){
        return ResponseEntity.ok(productoService.buscarPorNombre(nombre)); // 200
    }

    // BUSCAR POR PRECIO MIN MAX - GET /productos?min=*&max=*
    @GetMapping(params = {"min", "max"})
    public ResponseEntity<List<Producto>> buscarPorPrecio(@RequestParam BigDecimal min, @RequestParam BigDecimal max) {
        return ResponseEntity.ok(productoService.buscarPorPrecio(min, max));
    }

    // ORDENAR POR PRECIO - GET /productos?orden=precio
    @GetMapping(params= "orden")
    public ResponseEntity<List<Producto>> listaOrdenados(@RequestParam String orden) {
        if (!orden.equals("precio")) {
            throw new IllegalArgumentException("Orden no soportado: " + orden);
        }
        return ResponseEntity.ok(productoService.listarPorPrecioDescendente());
    }

    // GET /productos/valor-inventario
    @GetMapping("/valor-inventario")
    public ResponseEntity<BigDecimal> valorInventario(){
        return ResponseEntity.ok(productoService.calcularValorInventario());
    }

    // GET /productos/con-categoria
    @GetMapping("/con-categoria")
    public ResponseEntity<List<ProductoConCategoria>> listarConCategoria() {
        return ResponseEntity.ok(productoService.listarConCategoria());
    }
}
