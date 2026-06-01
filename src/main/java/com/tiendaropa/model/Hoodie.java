package com.tiendaropa.model;

import jakarta.persistence.Entity;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class Hoodie extends Producto {

    private boolean tieneCapucha;

    @Override
    public double calcularPrecioConDescuento() {
        return getPrecio() * 0.85;
    }
}