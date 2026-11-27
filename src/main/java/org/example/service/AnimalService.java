
package org.example.service;

import org.example.model.AnimalModel;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.ArrayList;
import java.util.List;

@Service
public class AnimalService {

    // Temporary in-memory data
    private final List<AnimalModel> animals = new ArrayList<>();

    public AnimalService() {
        animals.add(new AnimalModel(1L, "Dog", 3, "Mammal"));
        animals.add(new AnimalModel(2L, "Cat", 2, "Mammal"));
        animals.add(new AnimalModel(3L, "Eagle", 5, "Bird"));
    }

    // Get all animals
    public List<AnimalModel> getAllAnimals() {
        return animals;
    }

    // Get animal by ID
    public AnimalModel getAnimalById(Long id) {

        return animals.stream()
                .filter(animal -> animal.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Animal with ID " + id + " not found"
                ));
    }
    // Create animal
    public AnimalModel createAnimal(AnimalModel animal) {
        animals.add(animal);
        return animal;
    }
    public AnimalModel deleteAnimal(Long id) {

        // Find animal by ID
        AnimalModel animal = getAnimalById(id);

        // Remove animal from list
        animals.remove(animal);

        // Return deleted animal
        return animal;
    }
}
