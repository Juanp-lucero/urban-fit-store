package com.tiendaropa.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.tiendaropa.model.Pedido;
import com.tiendaropa.service.PedidoService;

@RestController
@RequestMapping("/pedidos")
@CrossOrigin("*")
public class PedidoController {

    @Autowired
    private PedidoService pedidoService;

    // LISTAR
    @GetMapping
    public List<Pedido> listar() {
        return pedidoService.listarPedidos();
    }

    // CREAR PEDIDO
    @PostMapping
    public Pedido guardar(
            @RequestBody Pedido pedido) {

        return pedidoService
                .guardarPedido(pedido);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Pedido obtener(
            @PathVariable Long id) {

        return pedidoService
                .obtenerPedido(id);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        pedidoService
                .eliminarPedido(id);
    }
}