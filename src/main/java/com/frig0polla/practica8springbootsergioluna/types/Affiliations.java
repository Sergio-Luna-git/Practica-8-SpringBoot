package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.boot.model.source.spi.FetchCharacteristics;

import java.util.HashSet;
import java.util.Set;

@Data
@Entity
@Table( name = "Affiliations")
public class Affiliations {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int id;

    @Column( nullable = true)
    private String affiliation;

    @ManyToMany(
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY,
            mappedBy = "lasAffiliations")
    private Set<Characters> theCharacters =  new HashSet<>();

}

