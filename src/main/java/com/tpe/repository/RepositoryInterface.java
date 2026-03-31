package com.tpe.repository;

import java.util.List;

public interface RepositoryInterface<T, ID> {
    //1 - save
    void save(T entity);
    //2 - findById
    T findById(ID identifier);
    //3 - findAll
    List<T> findAll();
    //4 - update
    void update(T entity);
    //5 - delete
    void delete(T entity);
}