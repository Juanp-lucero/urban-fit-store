package com.tiendaropa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tiendaropa.model.Producto;
import com.tiendaropa.repository.ProductoRepository;

@RestController
@RequestMapping("/productos")
@CrossOrigin(origins = "http://localhost:4200")
public class ProductoController {

    @Autowired
    private ProductoRepository repository;

    // LISTAR PRODUCTOS
    @GetMapping
    public List<Producto> listarProductos() {
        return repository.findAll();
    }

    // OBTENER PRODUCTO POR ID
    @GetMapping("/{id}")
    public Optional<Producto> obtenerPorId(
            @PathVariable Long id
    ) {
        return repository.findById(id);
    }

    // CREAR PRODUCTO
    @PostMapping
    public Producto crearProducto(
            @RequestBody Producto producto
    ) {
        return repository.save(producto);
    }

    // ACTUALIZAR PRODUCTO
    @PutMapping("/{id}")
    public Producto actualizarProducto(
            @PathVariable Long id,
            @RequestBody Producto productoActualizado
    ) {

        Producto producto =
                repository.findById(id)
                .orElseThrow();

        producto.setNombre(
                productoActualizado.getNombre());

        producto.setPrecio(
                productoActualizado.getPrecio());

        producto.setStock(
                productoActualizado.getStock());

        producto.setTalla(
                productoActualizado.getTalla());

        producto.setImagenUrl(
                productoActualizado.getImagenUrl());

        return repository.save(producto);
    }

    // ELIMINAR PRODUCTO
    @DeleteMapping("/{id}")
    public void eliminarProducto(
            @PathVariable Long id
    ) {
        repository.deleteById(id);
    }
}