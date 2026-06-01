package com.tiendaropa.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tiendaropa.model.Pago;
import com.tiendaropa.repository.PagoRepository;

@Service
public class PagoService {

    @Autowired
    private PagoRepository pagoRepository;

    // LISTAR
    public List<Pago> listarPagos() {
        return pagoRepository.findAll();
    }

    // GUARDAR
    public Pago guardarPago(
            Pago pago) {

        return pagoRepository.save(pago);
    }

    // BUSCAR POR ID
    public Pago obtenerPago(
            Long id) {

        return pagoRepository.findById(id)
                .orElse(null);
    }

    // ELIMINAR
    public void eliminarPago(
            Long id) {

        pagoRepository.deleteById(id);
    }
}