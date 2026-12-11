package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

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
            joinColumns = (
                    @JoinColumn(
                            name = "id_film",
                            foreignKey = @ForeignKey(name = "")
                    )
                    )
    )
}
