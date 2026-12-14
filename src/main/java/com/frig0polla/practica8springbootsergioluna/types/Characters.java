package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.JoinColumnOrFormula;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table(name = "characters")
public class Characters {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = true)
    private String name;

    @Column(nullable = true)
    private int height;

    @Column(nullable = true)
    private float mass;

    @Column(name = "hair_color",nullable = true)
    private String hairColor;

    @Column(name = "skin_color", nullable = true)
    private String skinColor;

    @Column(name = "eye_color", nullable = true)
    private String eyeColor;

    @Column(name = "birth_year", nullable = true)
    private String birthYear;

    @Column(nullable = true)
    private String gender;
    //manytoone para planet_id

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(
            name = "planet_id",
            foreignKey = @ForeignKey(name = "fk_char_planet"))
    private Planets planeta;

    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @JoinTable(
            name = "character_affiliations",
            joinColumns = {
                    @JoinColumn(
                            name = "id_character",
                            foreignKey = @ForeignKey(name = "FK_CHARAFF_CHARACT"))
            },
            inverseJoinColumns = {
                    @JoinColumn(
                            name = "id_affiliation",
                            foreignKey = @ForeignKey(name = "FK_CHARAFF_AFFIL"))
            }
    )
    private Set<Affiliations> theAffiliations = new HashSet<>();

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToMany(
            mappedBy = "theCharacters",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    private Set<Films> theFilms = new HashSet<>();
}
