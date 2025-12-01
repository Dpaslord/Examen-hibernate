package org.example.pelicula;

import org.example.utils.Repository;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar las operaciones CRUD de la entidad Pelicula.
 * Implementa la interfaz genérica Repository.
 */
public class PeliculaRepository implements Repository<Pelicula> {

    private final SessionFactory sessionFactory;

    /**
     * Constructor que recibe una SessionFactory de Hibernate.
     * @param sessionFactory La fábrica de sesiones para interactuar con la base de datos.
     */
    public PeliculaRepository(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    /**
     * Guarda o actualiza una película en la base de datos.
     * @param entity La película a guardar o actualizar.
     * @return La película guardada.
     */
    @Override
    public Pelicula save(Pelicula entity) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            session.merge(entity);
            session.getTransaction().commit();
            return entity;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    /**
     * (No implementado) Borra una película de la base de datos.
     * @param entity La película a borrar.
     * @return Un Optional vacío.
     */
    @Override
    public Optional<Pelicula> delete(Pelicula entity) {
        return Optional.empty();
    }

    /**
     * Busca una película por su ID.
     * @param id El ID de la película a buscar.
     * @return Un Optional que contiene la película si se encuentra, o vacío si no.
     */
    @Override
    public Optional<Pelicula> findById(Long id) {
        try (Session session = sessionFactory.openSession()) {
            return Optional.ofNullable(session.find(Pelicula.class, id.intValue()));
        } catch (Exception e) {
            e.printStackTrace();
            return Optional.empty();
        }
    }

    /**
     * Devuelve una lista con todas las películas de la base de datos.
     * @return Una lista de todas las películas.
     */
    @Override
    public List<Pelicula> findAll() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Pelicula", Pelicula.class).list();
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * (No implementado) Cuenta el número total de películas.
     * @return 0.
     */
    @Override
    public Long count() {
        return 0L;
    }
}
