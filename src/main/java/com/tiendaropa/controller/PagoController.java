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

import com.tiendaropa.model.Pago;
import com.tiendaropa.service.PagoService;

@RestController
@RequestMapping("/pagos")
@CrossOrigin("*")
public class PagoController {

    @Autowired
    private PagoService pagoService;

    // LISTAR
    @GetMapping
    public List<Pago> listar() {
        return pagoService.listarPagos();
    }

    // GUARDAR
    @PostMapping
    public Pago guardar(
            @RequestBody Pago pago) {

        return pagoService
                .guardarPago(pago);
    }

    // BUSCAR POR ID
    @GetMapping("/{id}")
    public Pago obtener(
            @PathVariable Long id) {

        return pagoService
                .obtenerPago(id);
    }

    // ELIMINAR
    @DeleteMapping("/{id}")
    public void eliminar(
            @PathVariable Long id) {

        pagoService
                .eliminarPago(id);
    }
}