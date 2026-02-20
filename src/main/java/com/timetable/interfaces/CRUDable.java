package com.timetable.interfaces;

import java.sql.SQLException;
import java.util.List;

/**
 * CRUDable Interface – Interface Segregation Principle (ISP).
 * Generic interface for basic CRUD operations.
 *
 * @param <T> the entity type this interface operates on
 */
public interface CRUDable<T> {

    /**
     * Inserts a new entity into the database.
     *
     * @param entity the entity to create
     * @throws SQLException if the insert operation fails
     */
    void create(T entity) throws SQLException;

    /**
     * Retrieves all entities from the database.
     *
     * @return a list of all entities
     * @throws SQLException if the select operation fails
     */
    List<T> readAll() throws SQLException;

    /**
     * Updates an existing entity in the database.
     *
     * @param entity the entity with updated values (must have valid id)
     * @throws SQLException if the update operation fails
     */
    void update(T entity) throws SQLException;

    /**
     * Deletes an entity from the database by its ID.
     *
     * @param id the primary key of the entity to delete
     * @throws SQLException if the delete operation fails
     */
    void delete(int id) throws SQLException;
}
