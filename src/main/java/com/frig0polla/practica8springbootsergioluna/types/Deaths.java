package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;
import org.hibernate.annotations.JoinColumnOrFormula;

@Data
@Entity
@Table( name = "Deaths")
public class Deaths {
    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int id;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne
    @JoinColumn(
            name = "id",
            foreignKey = @ForeignKey(name = "fk_death_charact"))
    private Characters character;


}
