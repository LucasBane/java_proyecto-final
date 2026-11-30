package com.techlab.tienda.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.math.BigDecimal;

import org.springframework.stereotype.Service;

import com.techlab.tienda.model.Producto;
import com.techlab.tienda.model.Categoria;
import com.techlab.tienda.util.Validador;
import com.techlab.tienda.dto.ProductoConCategoria;
import com.techlab.tienda.exception.ProductoNoEncontradoException;
import com.techlab.tienda.exception.ProductoDuplicadoException;
import com.techlab.tienda.repository.ProductoRepository;
import com.techlab.tienda.repository.CategoriaRepository;

// Capa de servicio del sistema.
// Se encarga de administrar los productos, el mantenimiento, y la validacion de los datos.
@Service // Indica que esta clase es un servicio de Spring, y permite que sea inyectada en otros componentes
public class ProductoService {

    // REPOSITORY
    private final ProductoRepository repository;
    private final CategoriaRepository categoriaRepository;

    public ProductoService(ProductoRepository repository, CategoriaRepository categoriaRepository){
        // Inyeccion por constructor
        this.repository = repository;
        this.categoriaRepository = categoriaRepository;
    }

    // Operaciones CRUD ( Create, read, update, delete )

    // POST /productos
    public Producto guardar(Producto p){
        Validador.validarProducto(p);
        validarNombreUnico(p.getNombre());

        // El id lo asigna la base: se ignora el que envie el cliente
        // Con id 0, save() hace un INSERT
        p.setId(0);
        p.setCategoria(obtenerCategoria(p));

        return repository.save(p);
    }

    // GET /productos
    public List<Producto> listarTodos(){
        return repository.findAll();
    }

    // GET /productos/{id}
    public Producto obtenerPorId(int id){
        Optional<Producto> resultado = repository.findById(id);
        if (resultado.isEmpty() ){
            throw new ProductoNoEncontradoException("No se pudo encontrar el producto con la ID " + id);
        }
        return resultado.get();
    }

    // Update:
    public Producto actualizar(int id, Producto nuevoProducto){
        // Primero buscamos el producto a actualizar.
        // Si no existe, lanza la excepcion 'ProductoNoEncontradoException' y se cancela la operacion.
        Producto p = obtenerPorId(id);

        // Validamos los datos antes de modificar.
        Validador.validarProducto(nuevoProducto);

        validarNombreUnico(nuevoProducto.getNombre())

        // Finalmente actualizamos los datos del producto.
        p.setNombre(nuevoProducto.getNombre());
        p.setPrecio(nuevoProducto.getPrecio());
        p.setStock(nuevoProducto.getStock());
        p.setCategoria(obtenerCategoria(nuevoProducto));

        return repository.save(p);
    }

    // DELETE /productos/{id}
    public void eliminar(int id){
        // Primero se busca, asi un id inexistente responde 404
        Producto p = obtenerPorId(id);
        repository.delete(p);
    }

    // GET /productos/categoria/{categoria}
    public List<Producto> listarPorCategoria(String categoria) {
        return repository.findByCategoriaNombre(categoria);
    }

    // GET /productos/stock-bajo (menos de 5 unidades)
    public List<Producto> listarStockBajo() {
        return repository.findByStockLessThan(5);
    }

    // GET /productos?nombre=*
    public List<Producto> buscarPorNombre(String texto){
        return repository.findByNombreContainingIgnoreCase(texto);
    }

    // GET /productos?min=*&max=*
    public List<Producto> buscarPorPrecio(BigDecimal min, BigDecimal max) {
        return repository.findByPrecioBetween(min, max);
    }

    // GET /productos?orden=precio
    public List<Producto> listarPorPrecioDescendente() {
        return repository.findAllByOrderByPrecioDesc();
    }

    // GET /categorias/{id}/productos
    public List<Producto> listarPorCategoriaId(int id) {
        return repository.findByCategoriaId(id);
    }

    // GET /producto/valor-inventario
    public BigDecimal calcularValorInventario() {
        BigDecimal valor = repository.calcularValorInventario();
        if (valor == null){
            return BigDecimal.ZERO;
        }
        return valor;
    }

    // GET /productos/con-categoria
    public List<ProductoConCategoria> listarConCategoria() {
        return repository.listarConCategoria();
    }

    /// METODOS AUXILIARES
    // Comprueba que la categoria enviada exista en la base y la devuelve completa
    private Categoria obtenerCategoria(Producto p){
        if (p.getCategoria() == null) {
            throw new IllegalArgumentException("La categoria es obligatoria.");
        }
        int idCategoria = p.getCategoria().getId();
        Optional<Categoria> resultado = categoriaRepository.findById(idCategoria);
        if (resultado.isEmpty()) {
            throw new IllegalArgumentException("No existe la categoria con id " + idCategoria);
        }
        return resultado.get();
    }

    // Lanza ProductoDuplicadoException si ya existe un producto con ese nombre
    private void validarNombreUnico(String nombre) {
        if (repository.existsByNombreIgnoreCase(nombre)) {
            throw new ProductoDuplicadoException("Ya existe un producto con el nombre: " + nombre);
        }
    }
}
