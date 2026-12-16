package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Mazo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @ManyToOne(optional = true)
    @JoinColumn(name = "identidadColor_id")
    private IdentidadColor identidadColor;

    @ManyToOne(optional = false)
    @JoinColumn(name = "formato_id")
    private Formato formato;

    @ManyToMany
    @JoinTable(
            name = "mazo-carta",
            joinColumns = @JoinColumn(name = "carta_id"),
            inverseJoinColumns = @JoinColumn(name = "mazo_id")
    )
    private Set<Carta> cartas = new HashSet<>();
}
