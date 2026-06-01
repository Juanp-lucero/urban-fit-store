package com.tiendaropa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiendaropa.model.Producto;
import com.tiendaropa.repository.ProductoRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    // LISTAR TODOS
    public List<Producto> listarProductos() {
        return productoRepository.findAll();
    }

    // GUARDAR PRODUCTO
    public Producto guardarProducto(Producto producto) {
        return productoRepository.save(producto);
    }

    // BUSCAR POR ID
    public Producto obtenerProducto(Long id) {
        return productoRepository.findById(id)
                .orElse(null);
    }

    // ACTUALIZAR PRODUCTO
    public Producto actualizarProducto(
            Long id,
            Producto productoActualizado) {

        Producto producto =
                productoRepository.findById(id)
                        .orElse(null);

        if (producto != null) {

            producto.setNombre(
                    productoActualizado.getNombre());

            producto.setPrecio(
                    productoActualizado.getPrecio());

            producto.setStock(
                    productoActualizado.getStock());

            producto.setTalla(
                    productoActualizado.getTalla());

            return productoRepository.save(producto);
        }

        return null;
    }

    // ELIMINAR PRODUCTO
    public void eliminarProducto(Long id) {
        productoRepository.deleteById(id);
    }
}