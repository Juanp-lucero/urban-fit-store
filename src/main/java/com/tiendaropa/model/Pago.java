package com.tiendaropa.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pago")
public class Pago {

    @Id
    @GeneratedValue(strategy =
            GenerationType.IDENTITY)
    private Long id;

    private String metodoPago;

    // PENDIENTE, PAGADO, FALLIDO
    private String estado;

    private double monto;

    @OneToOne
    @JoinColumn(name = "pedido_id")
    @JsonIgnoreProperties("pago")
    private Pedido pedido;

    public Pago() {
    }

    public Long getId() {
        return id;
    }

    public String getMetodoPago() {
        return metodoPago;
    }

    public void setMetodoPago(
            String metodoPago) {

        this.metodoPago = metodoPago;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(
            String estado) {

        this.estado = estado;
    }

    public double getMonto() {
        return monto;
    }

    public void setMonto(
            double monto) {

        this.monto = monto;
    }

    public Pedido getPedido() {
        return pedido;
    }

    public void setPedido(
            Pedido pedido) {

        this.pedido = pedido;
    }
}