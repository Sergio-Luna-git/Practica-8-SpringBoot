package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Entity
@Table(name = "deaths")
public class Deaths {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int id;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(
            name = "id_character",
            foreignKey = @ForeignKey(name = "fk_death_charact"))
    private Characters character;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(
            name = "id_killer",
            foreignKey = @ForeignKey(name = "fk_death_killer"))
    private Characters killer;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(
            name = "id_film",
            foreignKey = @ForeignKey(name = "fk_death_film"))
    private Films film;
}
