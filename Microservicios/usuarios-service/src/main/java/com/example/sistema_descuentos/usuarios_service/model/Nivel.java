package com.example.sistema_descuentos.usuarios_service.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "nivel")
public class Nivel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true)
    private String nombreNivel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "condiciones_id", foreignKey = @ForeignKey(name = "fk_nivel_condiciones"))
    private Condiciones condiciones;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombreNivel() {
        return nombreNivel;
    }

    public void setNombreNivel(String nombreNivel) {
        this.nombreNivel = nombreNivel;
    }

    public Condiciones getCondiciones() {
        return condiciones;
    }

    public void setCondiciones(Condiciones condiciones) {
        this.condiciones = condiciones;
    }
}
