



package com.example.location.Repository;

import com.example.location.Entity.Renter.Organization;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public class OrganizationRepository extends InMemoryRepository<Organization> {

    @Override
    protected Long getId(Organization entity) {
        // Similaire aux autres, nécessite un ID dans l'entité
        return null;
    }

    @Override
    protected void setId(Organization entity, Long id) {
        // Similaire aux autres, nécessite un ID dans l'entité
    }

    // Méthodes de recherche personnalisées
    public Optional<Organization> findByName(String name) {
        return entities.values().stream()
                .filter(org -> org.name().equalsIgnoreCase(name))
                .findFirst();
    }
}