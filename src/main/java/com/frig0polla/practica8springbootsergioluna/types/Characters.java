package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name = "Characters")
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


}
