package com.tiendaropa.service;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiendaropa.model.Pedido;
import com.tiendaropa.repository.PedidoRepository;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    // LISTAR
    public List<Pedido> listarPedidos() {
        return pedidoRepository.findAll();
    }

    // GUARDAR PEDIDO
    public Pedido guardarPedido(
            Pedido pedido) {

        pedido.setFecha(
                LocalDateTime.now());

        return pedidoRepository
                .save(pedido);
    }

    // BUSCAR POR ID
    public Pedido obtenerPedido(
            Long id) {

        return pedidoRepository
                .findById(id)
                .orElse(null);
    }

    // ELIMINAR
    public void eliminarPedido(
            Long id) {

        pedidoRepository
                .deleteById(id);
    }
}