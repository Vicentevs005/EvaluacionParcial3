package com.example.sistema_descuentos.descuentos_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "descuento")
public class Descuento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private Double valorDescuento;

    @Column(nullable = false)
    private String descripcion;

    @Column(name = "franquicia_id", nullable = false)
    private Integer franquiciaId;

    @Column(name = "tipo_descuento_id", nullable = false)
    private Integer tipoDescuentoId;

    @Column(name = "comuna_id", nullable = false)
    private Integer comunaId;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Double getValorDescuento() {
        return valorDescuento;
    }

    public void setValorDescuento(Double valorDescuento) {
        this.valorDescuento = valorDescuento;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Integer getFranquiciaId() {
        return franquiciaId;
    }

    public void setFranquiciaId(Integer franquiciaId) {
        this.franquiciaId = franquiciaId;
    }

    public Integer getTipoDescuentoId() {
        return tipoDescuentoId;
    }

    public void setTipoDescuentoId(Integer tipoDescuentoId) {
        this.tipoDescuentoId = tipoDescuentoId;
    }

    public Integer getComunaId() {
        return comunaId;
    }

    public void setComunaId(Integer comunaId) {
        this.comunaId = comunaId;
    }
}
