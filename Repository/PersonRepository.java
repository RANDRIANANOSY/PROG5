


package com.example.location.Repository;

import com.example.location.Entity.Renter.Person;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Repository
public class PersonRepository extends InMemoryRepository<Person> {

    @Override
    protected Long getId(Person entity) {
        // Similaire aux autres, nécessite un ID dans l'entité
        return null;
    }

    @Override
    protected void setId(Person entity, Long id) {
        // Similaire aux autres, nécessite un ID dans l'entité
    }

    // Méthodes de recherche personnalisées
    public Optional<Person> findByName(String name) {
        return entities.values().stream()
                .filter(person -> person.name().equalsIgnoreCase(name))
                .findFirst();
    }

    public List<Person> findByNameContaining(String namePart) {
        return entities.values().stream()
                .filter(person -> person.name().toLowerCase().contains(namePart.toLowerCase()))
                .collect(Collectors.toList());
    }
}

