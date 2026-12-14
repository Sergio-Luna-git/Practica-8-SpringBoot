package com.frig0polla.practica8springbootsergioluna.repositories;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.apache.logging.log4j.spi.ObjectThreadContextMap;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import java.util.List;

@Component
@Repository
@Transactional
public class Consultas {
    @PersistenceContext
    private EntityManager entityManager;

    //Personajes, planeta de origen y películas
    // en las que aparecen. Muestra el nombre de cada
    // personaje, el nombre de su planeta de origen
    // y el título de cada película en la que aparece.

    public List<Object[]> consulta1() {
        return entityManager
                .createQuery(
                        "select c.name, p.name, f.title " +
                                "from characters c " +
                                "" +
                                        "" +
                                        ""
                ).getResultList();
    }
}
