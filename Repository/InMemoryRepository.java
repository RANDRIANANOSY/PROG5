

package com.example.location.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

public abstract class InMemoryRepository<T> {

    protected final Map<Long, T> entities = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // Méthode abstraite pour obtenir l'ID de l'entité (à implémenter dans les sous-classes)
    protected abstract Long getId(T entity);
    protected abstract void setId(T entity, Long id);

    public T save(T entity) {
        Long id = getId(entity);
        if (id == null || id == 0) {
            id = nextId.getAndIncrement();
            setId(entity, id);
        }
        entities.put(id, entity);
        return entity;
    }

    public Optional<T> findById(Long id) {
        return Optional.ofNullable(entities.get(id));
    }

    public List<T> findAll() {
        return new ArrayList<>(entities.values());
    }

    public void delete(T entity) {
        entities.remove(getId(entity));
    }
}