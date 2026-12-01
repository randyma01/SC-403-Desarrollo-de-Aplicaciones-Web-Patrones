package com.tienda.domain;

import jakarta.persistence.*;
import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@Entity
@Table(name = "factura")
@NoArgsConstructor 
@AllArgsConstructor
public class Factura implements Serializable {
    private static final long serialVersionUID = 1L;

    public void setIdFactura(Integer idFactura) {
        this.idFactura = idFactura;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }

    public void setTotal(BigDecimal total) {
        this.total = total;
    }

    public void setEstado(EstadoFactura estado) {
        this.estado = estado;
    }

    public void setFechaCreacion(LocalDateTime fechaCreacion) {
        this.fechaCreacion = fechaCreacion;
    }

    public void setFechaModificacion(LocalDateTime fechaModificacion) {
        this.fechaModificacion = fechaModificacion;
    }

    public void setVentas(List<Venta> ventas) {
        this.ventas = ventas;
    }

    public static long getSerialVersionUID() {
        return serialVersionUID;
    }

    public Integer getIdFactura() {
        return idFactura;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public LocalDateTime getFecha() {
        return fecha;
    }

    public BigDecimal getTotal() {
        return total;
    }

    public EstadoFactura getEstado() {
        return estado;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public LocalDateTime getFechaModificacion() {
        return fechaModificacion;
    }

    public List<Venta> getVentas() {
        return ventas;
    }

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_factura")
    private Integer idFactura;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "id_usuario") // Nombre de la columna FK en la tabla factura
    private Usuario usuario;
    private LocalDateTime fecha;
    private BigDecimal total;    
    @Enumerated(EnumType.STRING) // Mapea el enum de Java al campo ENUM de SQL como un String
    private EstadoFactura estado;

    @Column(name = "fecha_creacion", updatable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "fecha_modificacion")
    private LocalDateTime fechaModificacion;

    @OneToMany(mappedBy = "factura", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Venta> ventas;
}