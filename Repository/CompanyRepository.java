
package com.example.location.Repository;

import com.example.location.Entity.Renter.Company;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class CompanyRepository extends InMemoryRepository<Company> {

    @Override
    protected Long getId(Company entity) {
        // Similaire aux autres, nécessite un ID dans l'entité
        return null;
    }

    @Override
    protected void setId(Company entity, Long id) {
        // Similaire aux autres, nécessite un ID dans l'entité
    }

    // Méthodes de recherche personnalisées
    public Optional<Company> findByName(String name) {
        return entities.values().stream()
                .filter(company -> company.name().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Company> findByNameStartingWith(String prefix) {
        return entities.values().stream()
                .filter(company -> company.name().toLowerCase().startsWith(prefix.toLowerCase()))
                .collect(Collectors.toList());
    }
}
