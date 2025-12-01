package org.example.opinion;

import org.example.utils.Repository;
import org.hibernate.SessionFactory;
import org.hibernate.Session;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para gestionar las operaciones CRUD de la entidad Opinion.
 * Implementa la interfaz genérica Repository.
 */
public class OpinionRepository implements Repository<Opinion> {

    SessionFactory sessionFactory;

    /**
     * Constructor que recibe una SessionFactory de Hibernate.
     * @param sessionFactory La fábrica de sesiones para interactuar con la base de datos.
     */
    public OpinionRepository(SessionFactory sessionFactory) {
        this.sessionFactory=sessionFactory;
    }

    /**
     * (No implementado) Guarda o actualiza una opinión en la base de datos.
     * @param entity La opinión a guardar o actualizar.
     * @return null.
     */
    @Override
    public Opinion save(Opinion entity) {
        return null;
    }

    /**
     * (No implementado) Borra una opinión de la base de datos.
     * @param entity La opinión a borrar.
     * @return Un Optional vacío.
     */
    @Override
    public Optional<Opinion> delete(Opinion entity) {
        return Optional.empty();
    }

    /**
     * (No implementado) Busca una opinión por su ID.
     * @param id El ID de la opinión a buscar.
     * @return Un Optional vacío.
     */
    @Override
    public Optional<Opinion> findById(Long id) {
        return Optional.empty();
    }

    /**
     * Devuelve una lista con todas las opiniones de la base de datos.
     * @return Una lista de todas las opiniones.
     */
    @Override
    public List<Opinion> findAll() {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            List<Opinion> opinions = session.createQuery("FROM Opinion", Opinion.class).getResultList();
            session.getTransaction().commit();
            return opinions;
        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }

    /**
     * (No implementado) Cuenta el número total de opiniones.
     * @return null.
     */
    @Override
    public Long count() {
        return null;
    }
}
