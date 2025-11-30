


package com.example.location.Repository;

import com.example.location.Entity.Rentable.SonosSpeaker;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.stream.Collectors;

@Repository
public class SonosSpeakerRepository extends InMemoryRepository<SonosSpeaker> {

    @Override
    protected Long getId(SonosSpeaker entity) {
        // Similaire à CarRepository, nécessite un ID dans l'entité
        return null;
    }

    @Override
    protected void setId(SonosSpeaker entity, Long id) {
        // Similaire à CarRepository, nécessite un ID dans l'entité
    }

    // Méthodes de recherche personnalisées
    public List<SonosSpeaker> findByType(String type) {
        return entities.values().stream()
                .filter(speaker -> speaker.type().equalsIgnoreCase(type))
                .collect(Collectors.toList());
    }

    public List<SonosSpeaker> findByDailyRentalPriceGreaterThan(double price) {
        return entities.values().stream()
                .filter(speaker -> speaker.dailyRentalPrice() > price)
                .collect(Collectors.toList());
    }
}

