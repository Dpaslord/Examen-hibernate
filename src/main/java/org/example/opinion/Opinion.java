package org.example.opinion;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.example.pelicula.Pelicula;

/**
 * Entidad que representa una opinión sobre una película.
 * Contiene el texto de la opinión, el usuario que la emite, una puntuación
 * y la película a la que está asociada.
 */
@Getter
@Setter
@Entity
@Table(name = "opinion", schema = "hibernate")
public class Opinion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false)
    private Integer id;

    @Lob
    @Column(name = "descripcion")
    private String descripcion;

    @Column(name = "usuario", nullable = false, length = 64)
    private String usuario;

    @Column(name = "puntuacion")
    private Integer puntuacion;

    @ManyToOne
    @JoinColumn(name="pelicula_id")
    private Pelicula peliculaId;

}
