    package com.tiendaropa.model;

    import java.time.LocalDateTime;
    import java.util.List;

    import com.fasterxml.jackson.annotation.JsonIgnore;
    import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

    import jakarta.persistence.CascadeType;
    import jakarta.persistence.Entity;
    import jakarta.persistence.GeneratedValue;
    import jakarta.persistence.GenerationType;
    import jakarta.persistence.Id;
    import jakarta.persistence.JoinColumn;
    import jakarta.persistence.JoinTable;
    import jakarta.persistence.ManyToMany;
    import jakarta.persistence.ManyToOne;
    import jakarta.persistence.OneToOne;
    import jakarta.persistence.Table;

    @Entity
    @Table(name = "pedido")
    public class Pedido {

        @Id
        @GeneratedValue(strategy =
                GenerationType.IDENTITY)
        private Long id;

        private LocalDateTime fecha;

        private double total;

        @ManyToOne
        @JoinColumn(name = "cliente_id")
        @JsonIgnoreProperties("pedidos")
        private Cliente cliente;

        @ManyToMany
        @JoinTable(
                name = "pedido_producto",
                joinColumns =
                @JoinColumn(name = "pedido_id"),
                inverseJoinColumns =
                @JoinColumn(name = "producto_id")
        )
        private List<Producto> productos;

        @OneToOne(
                mappedBy = "pedido",
                cascade = CascadeType.ALL
        )
        @JsonIgnore
        private Pago pago;

        public Pedido() {
        }

        public Long getId() {
            return id;
        }

        public LocalDateTime getFecha() {
            return fecha;
        }

        public void setFecha(
                LocalDateTime fecha) {

            this.fecha = fecha;
        }

        public double getTotal() {
            return total;
        }

        public void setTotal(
                double total) {

            this.total = total;
        }

        public Cliente getCliente() {
            return cliente;
        }

        public void setCliente(
                Cliente cliente) {

            this.cliente = cliente;
        }

        public List<Producto> getProductos() {
            return productos;
        }

        public void setProductos(
                List<Producto> productos) {

            this.productos = productos;
        }

        public Pago getPago() {
            return pago;
        }

        public void setPago(
                Pago pago) {

            this.pago = pago;
        }
    }