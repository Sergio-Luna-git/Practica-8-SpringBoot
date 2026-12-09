package com.frig0polla.practica8springbootsergioluna.types;

import jakarta.persistence.*;
import lombok.Data;
import lombok.ToString;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity

@Table(name = "planets")
public class Planets {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    private int id;

    @Column(nullable = true)
    private String name;

    @Column(nullable = true)
    private int rotation_period;

    @Column(nullable = true)
    private int orbital_period;

    @Column(nullable = true)
    private int diameter;

    @Column(nullable = true)
    private String climate;

    @Column(nullable = true)
    private String gravity;

    @Column(nullable = true)
    private String terrain;

    @Column(name = "surface_water", nullable = true)
    private String surfaceWater;

    @Column(nullable = true)
    private Long population;

    @CreationTimestamp
    @Column(name = "created_date", nullable = true)
    private LocalDate createdDate;

    @UpdateTimestamp
    @Column(name = "update_time", nullable = true)
    private LocalDate updateTime;

    @Column(nullable = true)
    private String url;

    @OneToMany(
            mappedBy = "elPlaneta",
            cascade = CascadeType.PERSIST,
            fetch = FetchType.LAZY)
    @ToString.Exclude
    private List<Characters> losPersonajes = new ArrayList<>();


}
