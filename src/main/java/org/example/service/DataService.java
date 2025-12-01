package org.example.service;

import org.example.opinion.Opinion;
import org.example.opinion.OpinionRepository;
import org.example.pelicula.Pelicula;
import org.example.pelicula.PeliculaRepository;
import org.example.utils.DataProvider;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.stream.Collectors;

/**
 * Servicio de datos que centraliza la lógica de negocio y el acceso a los repositorios.
 * Proporciona una capa de abstracción sobre las operaciones de la base de datos.
 */
public class DataService {

    private final PeliculaRepository peliculaRepository;
    private final OpinionRepository opinionRepository;
    private final SessionFactory sessionFactory;

    /**
     * Constructor que inicializa los repositorios y la SessionFactory.
     */
    public DataService() {
        this.sessionFactory = DataProvider.getSessionFactory();
        this.peliculaRepository = new PeliculaRepository(sessionFactory);
        this.opinionRepository = new OpinionRepository(sessionFactory);
    }

    /**
     * Cierra la SessionFactory de Hibernate para liberar recursos.
     */
    public void close() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }

    /**
     * Historia de Usuario: Registro de nuevas películas.
     * Registra una nueva película en la base de datos.
     * @param pelicula La película a registrar.
     * @return La película guardada con su ID asignado.
     */
    public Pelicula registrarPelicula(Pelicula pelicula) {
        return peliculaRepository.save(pelicula);
    }

    /**
     * Historia de Usuario: Obtener opiniones de un usuario en específico.
     * Busca y devuelve todas las opiniones asociadas a un nombre de usuario.
     * @param usuario El nombre del usuario cuyas opiniones se quieren obtener.
     * @return Una lista de opiniones del usuario especificado.
     */
    public List<Opinion> obtenerOpinionesDeUsuario(String usuario) {
        return opinionRepository.findAll().stream().filter(opinion -> opinion.getUsuario().equalsIgnoreCase(usuario)).collect(Collectors.toList());
    }

    /**
     * Historia de Usuario: Añadir opiniones a una película ya existente.
     * Asocia una nueva opinión a una película existente, buscada por su ID.
     * @param idPelicula El ID de la película a la que se añadirá la opinión.
     * @param opinion La opinión a añadir.
     */
    public void anadirOpinionAPelicula(Long idPelicula, Opinion opinion) {
        peliculaRepository.findById(idPelicula).ifPresent(pelicula -> {
            pelicula.addOpinion(opinion);
            peliculaRepository.save(pelicula);
        });
    }

    /**
     * Historia de Usuario: Listado de películas con baja puntuación.
     * Devuelve una lista de películas cuya puntuación media es inferior a un umbral.
     * @param puntuacionMinima El umbral de puntuación para considerar una película como de baja puntuación.
     * @return Una lista de películas con una puntuación media baja.
     */
    public List<Pelicula> listadoPeliculasBajaPuntuacion(int puntuacionMinima) {
        return peliculaRepository.findAll().stream()
                .filter(pelicula -> {
                    double averageScore = pelicula.getOpinions().stream().mapToInt(Opinion::getPuntuacion).average().orElse(0.0);
                    return averageScore < puntuacionMinima;
                }).collect(Collectors.toList());
    }
}
