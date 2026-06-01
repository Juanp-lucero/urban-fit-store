
package com.tiendaropa.model;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Inheritance;
import jakarta.persistence.InheritanceType;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



@Entity
@Table(name = "producto")

@Inheritance(strategy = InheritanceType.JOINED)

@Data
@NoArgsConstructor
@AllArgsConstructor

@JsonTypeInfo(
    use = JsonTypeInfo.Id.NAME,
    include = JsonTypeInfo.As.PROPERTY,
    property = "tipo"
)

@JsonSubTypes({
    @JsonSubTypes.Type(
        value = Camisa.class,
        name = "camisa"
    ),

    @JsonSubTypes.Type(
        value = Hoodie.class,
        name = "hoodie"
    ),

    @JsonSubTypes.Type(
        value = Gorra.class,
        name = "gorra"
    )
})
public abstract class Producto {

    @Id
    @GeneratedValue(
        strategy =
        GenerationType.IDENTITY
    )
    private Long id;

    private String nombre;

    private double precio;

    private int stock;

    private String talla;

    private String genero;

    // NUEVO
    private String imagenUrl;

    // MÉTODO ABSTRACTO
    public abstract double
    calcularPrecioConDescuento();
}