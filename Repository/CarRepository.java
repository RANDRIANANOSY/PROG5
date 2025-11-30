




package com.example.location.Repository;

import com.example.location.Entity.Rentable.Car;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;

@Repository
public class CarRepository extends InMemoryRepository<Car> {

    // Simuler l'ID pour l'entité Car (nécessite une modification de l'entité Car pour inclure un ID)
    // Pour l'instant, nous allons simuler que l'entité Car a un champ 'id' de type Long.
    // L'entité Car doit être modifiée pour inclure un ID.

    @Override
    protected Long getId(Car entity) {
        // Supposons que l'entité Car a une méthode getId()
        // Comme nous n'avons pas le code source de Car, nous devons faire une hypothèse.
        // Pour la simulation, nous allons utiliser un ID interne pour le Map.
        // C'est une simplification pour l'exemple.
        return null; // Doit être adapté si l'entité Car est modifiée
    }

    @Override
    protected void setId(Car entity, Long id) {
        // Supposons que l'entité Car a une méthode setId(Long id)
        // Doit être adapté si l'entité Car est modifiée
    }

    // Méthodes de recherche personnalisées
    public List<Car> findByBrand(String brand) {
        HashMap<Object, Object> entities;
        return entities.values().stream()
                .filter(car -> car.brand().equalsIgnoreCase(brand))
                .collect(Collectors.toList());
    }

    public List<Car> findByDailyRentalPriceLessThan(double price) {
        return entities.values().stream()
                .filter(car -> car.dailyRentalPrice() < price)
                .collect(Collectors.toList());
    }
}