package com.example.ProyectoMagic.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "mazo_torneo_usuario",
        uniqueConstraints = @UniqueConstraint(columnNames = {"usuario_id", "torneo_id"})
)
@Getter
@Setter
@NoArgsConstructor
public class MazoTorneoUsuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(optional = false)
    @JoinColumn(name = "usuario_id")
    private Usuario usuario;

    @ManyToOne(optional = false)
    @JoinColumn(name = "torneo_id")
    private Torneo torneo;

    @ManyToOne(optional = false)
    @JoinColumn(name = "mazo_id")
    private Mazo mazo;
}
