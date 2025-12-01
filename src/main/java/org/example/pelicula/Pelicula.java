package org.example.pelicula;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.opinion.Opinion;

import java.util.ArrayList;
import java.util.List;
import java.util.logging.Logger;

/**
 * Entidad que representa una película en la base de datos.
 * Contiene información sobre el título y una lista de opiniones asociadas.
 */
@Getter
@Setter
@Entity
@Table(name = "pelicula", schema = "hibernate")
public class Pelicula {

    private static final Logger logger = Logger.getLogger(Pelicula.class.getName());

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Column(name = "titulo", nullable = false)
    private String titulo;

    @OneToMany(cascade = {CascadeType.ALL}, mappedBy = "peliculaId", fetch = FetchType.EAGER)
    private List<Opinion> opinions = new ArrayList<>();

    /**
     * Añade una opinión a la lista de opiniones de la película.
     * Establece la relación bidireccional entre la película y la opinión.
     * @param opinion La opinión que se va a añadir.
     */
    public void addOpinion(Opinion opinion) {
        opinion.setPeliculaId(this);
        this.opinions.add(opinion);
        logger.info("Opinión añadida a la película " + this.getTitulo());
    }
}
