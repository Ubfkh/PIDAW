package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Entity
@Table(name = "formatos")
@Getter
@Setter
@NoArgsConstructor
public class Formato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String reglas;

    @OneToMany(mappedBy = "formato")
    private List<Mazo> mazos;

    @ManyToMany(mappedBy = "legalities")
    private Set<Carta> cartas = new HashSet<>();

    @OneToMany(mappedBy = "formato")
    private List<Torneo> torneos;
}
