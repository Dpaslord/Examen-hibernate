package org.example.utils;

import java.util.List;
import java.util.Optional;

/**
 * Interfaz genérica para un repositorio de datos (Repository Pattern).
 * Define las operaciones CRUD (Crear, Leer, Actualizar, Borrar) básicas
 * que deben implementar los repositorios de entidades.
 * @param <T> El tipo de la entidad que gestiona el repositorio.
 */
public interface Repository<T> {

    /**
     * Guarda o actualiza una entidad en la base de datos.
     * @param entity La entidad a guardar o actualizar.
     * @return La entidad guardada.
     */
    T save(T entity);

    /**
     * Borra una entidad de la base de datos.
     * @param entity La entidad a borrar.
     * @return Un Optional que contiene la entidad borrada si la operación tuvo éxito.
     */
    Optional<T> delete(T entity);

    /**
     * Busca una entidad por su ID.
     * @param id El ID de la entidad a buscar.
     * @return Un Optional que contiene la entidad si se encuentra, o vacío si no.
     */
    Optional<T> findById(Long id);

    /**
     * Devuelve una lista con todas las entidades de un tipo.
     * @return Una lista de todas las entidades.
     */
    List<T> findAll();

    /**
     * Cuenta el número total de entidades de un tipo.
     * @return El número total de entidades.
     */
    Long count();

}
