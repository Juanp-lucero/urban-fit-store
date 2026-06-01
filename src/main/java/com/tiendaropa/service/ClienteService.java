package com.tiendaropa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiendaropa.model.Cliente;
import com.tiendaropa.repository.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    // LISTAR
    public List<Cliente> listarClientes() {
        return clienteRepository.findAll();
    }

    // GUARDAR
    public Cliente guardarCliente(
            Cliente cliente) {

        return clienteRepository.save(cliente);
    }

    // BUSCAR POR ID
    public Cliente obtenerCliente(
            Long id) {

        return clienteRepository.findById(id)
                .orElse(null);
    }

    // ACTUALIZAR
    public Cliente actualizarCliente(
            Long id,
            Cliente clienteActualizado) {

        Cliente cliente =
                clienteRepository.findById(id)
                        .orElse(null);

        if (cliente != null) {

            cliente.setNombre(
                    clienteActualizado.getNombre());

            cliente.setApellido(
                    clienteActualizado.getApellido());

            cliente.setCorreo(
                    clienteActualizado.getCorreo());

            cliente.setTelefono(
                    clienteActualizado.getTelefono());

            cliente.setDireccion(
                    clienteActualizado.getDireccion());

            return clienteRepository.save(cliente);
        }

        return null;
    }

    // ELIMINAR
    public void eliminarCliente(Long id) {
        clienteRepository.deleteById(id);
    }
}