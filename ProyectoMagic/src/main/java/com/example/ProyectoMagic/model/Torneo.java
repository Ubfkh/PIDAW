package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.sql.Date;
import java.util.List;

@Entity
@Table(name = "torneos")
@Getter
@Setter
@NoArgsConstructor
public class Torneo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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

    @OneToMany(mappedBy = "torneo")
    private List<MazoTorneoUsuario> inscripciones;
}
