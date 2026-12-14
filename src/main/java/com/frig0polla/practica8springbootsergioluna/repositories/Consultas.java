package com.frig0polla.practica8springbootsergioluna.repositories;


import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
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
                                "from Characters c " +
                                "join c.planeta p " +
                                "join c.theFilms f ",
                        Object[].class
                ).getResultList();
    }

    //Número de personajes por afiliación y película.
    // Obtén, para cada combinación de afiliación y película,
    // cuántos personajes distintos con esa afiliación aparecen
    // en esa película.

    public List<Object[]> consulta2() {
        return entityManager
                .createQuery(
                        "select a.affiliation, f.title, count(distinct c) " +
                                "from Characters c " +
                                "join c.theAffiliations a " +
                                "join c.theFilms f " +
                                "group by a.affiliation, f.title ",
                        Object[].class
                ).getResultList();
    }

    //Muertes: quién muere, quién mata, planeta de cada uno y película.
    // Muestra todas las muertes registradas indicando: nombre del personaje
    // que muere y su planeta; nombre del personaje que lo mata y su planeta;
    // y el título de la película en la que ocurre.

    public List<Object[]> consulta3() {
        return entityManager
                .createQuery(
                        "select c.name, pc.name, k.name, pk.name, f.title " +
                                "from Deaths d " +
                                "left join d.character c " +
                                "left join c.planeta pc " +
                                " join d.killer k " +
                                "left join k.planeta pk " +
                                "left join d.film f ",
                        Object[].class
                ).getResultList();
    }

    //Personajes por planeta y número de películas en las que participan. Para
    // cada planeta, muestra cuántos personajes proceden de ese planeta y en cuántas
    // películas distintas han aparecido en total esos personajes.

    public List<Object[]> consulta4() {
        return entityManager
                .createQuery(
                        "select p.name, count( distinct c), count(distinct f) " +
                                "from Planets p " +
                                "left join p.losPersonajes c " +
                                "left join c.theFilms f " +
                                "group by p.id, p.name",
                        Object[].class
                ).getResultList();
    }

    //Muertes por película y afiliación del asesino. Muestra, para cada película y
    // afiliación del asesino, cuántas muertes se han producido.

    public List<Object[]> consulta5() {
        return entityManager
                .createQuery(
                        "select f.title, ak.affiliation, count(d) " +
                                "from Deaths d " +
                                "left join d.film f " +
                                "left join d.killer k " +
                                "left join k.theAffiliations ak " +
                                "group by f.title, ak.affiliation",
                        Object[].class
                ).getResultList();
    }
}
