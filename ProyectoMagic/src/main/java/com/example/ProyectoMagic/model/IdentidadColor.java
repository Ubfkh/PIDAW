package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class IdentidadColor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    @OneToMany(mappedBy = "identidadColor")
    private List<Mazo> mazos;

    @OneToMany(mappedBy = "identidadColor")
    private List<Carta> cartas;

    @OneToMany(mappedBy = "identidadColor")
    private List<Torneo> torneos;
}
