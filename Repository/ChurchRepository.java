




package com.example.location.Repository;

import com.example.location.Entity.Renter.Church;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class ChurchRepository extends InMemoryRepository<Church> {

    @Override
    protected Long getId(Church entity) {
        // Similaire aux autres, nécessite un ID dans l'entité
        return null;
    }

    @Override
    protected void setId(Church entity, Long id) {
        // Similaire aux autres, nécessite un ID dans l'entité
    }

    // Méthodes de recherche personnalisées
    public Optional<Church> findByName(String name) {
        return entities.values().stream()
                .filter(church -> church.name().equalsIgnoreCase(name))
                .findFirst();
    }
}


