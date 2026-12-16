package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column
    private float precio;

    @Column(nullable = false)
    private String lugar;

    @Column(nullable = false)
    private Date fecha;

    @Column(nullable = false)
    private String descripcion;

    @ManyToOne(optional = true)
    @JoinColumn(name = "identidadColor_id")
    private IdentidadColor identidadColor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "formato_id")
    private Formato formato;
}
