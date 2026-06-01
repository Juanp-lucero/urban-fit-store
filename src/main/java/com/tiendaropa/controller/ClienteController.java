package com.tiendaropa.controller;

import java.util.List;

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

import com.tiendaropa.model.Cliente;
import com.tiendaropa.service.ClienteService;

@RestController
@RequestMapping("/clientes")
@CrossOrigin("*")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    // LISTAR
    @GetMapping
    public List<Cliente> listar() {
        return clienteService.listarClientes();
    }

    // GUARDAR
    @PostMapping
    public Cliente guardar(
            @RequestBody Cliente cliente) {

        return clienteService
                .guardarCliente(cliente);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Cliente obtener(
            @PathVariable Long id) {

        return clienteService
                .obtenerCliente(id);
    }

    // ACTUALIZAR
    @PutMapping("/{id}")
    public Cliente actualizar(
            @PathVariable Long id,
            @RequestBody Cliente cliente) {

        return clienteService
                .actualizarCliente(id, cliente);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        clienteService
                .eliminarCliente(id);
    }
}