package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "films")
public class Films {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int id;

    @Column
    private String episode;

    @Column
    private String title;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_films",
            joinColumns = @JoinColumn(
                    name = "id_film",
                    foreignKey = @ForeignKey(name = "FK_CHARFILM_FILM")),
            inverseJoinColumns = @JoinColumn(
                    name = "id_character",
                    foreignKey = @ForeignKey(name = "FK_CHARFILM_CHARACTER"))
    )
    private Set<Characters> theCharacters = new HashSet<>();

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @OneToMany(
            mappedBy = "film",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private Set<Deaths> theDeaths = new HashSet<>();
}
