package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "cartas")
@Getter
@Setter
@NoArgsConstructor
public class Carta {

    @Id
    private String oracle_id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private String printed_name;

    @Column(nullable = false)
    private String scryfall_uri;

    @Column(nullable = false)
    private String image_uris;

    @Column(nullable = false)
    private String mana_cost;

    @Column(nullable = false)
    private int cmc;

    @Column(nullable = false)
    private String type_line;

    @Column
    private String power;

    @Column
    private String toughness;

    @Column(nullable = false)
    private String colors;

    @Column(nullable = false)
    private boolean game_changer;

    @Column
    private String card_back_id;

    @ManyToOne(optional = true)
    @JoinColumn(name = "identidadColor_id")
    private IdentidadColor identidadColor;

    @ManyToMany
    @JoinTable(
            name = "formato-carta",
            joinColumns = @JoinColumn(name = "formato_id"),
            inverseJoinColumns = @JoinColumn(name = "carta_id")
    )
    private Set<Formato> legalities = new HashSet<>();
}
