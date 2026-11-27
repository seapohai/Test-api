
package org.example.controller;

import org.example.model.AnimalModel;
import org.example.service.AnimalService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/animals")
public class AnimalController {

    private final AnimalService animalService;

    // Constructor Injection
    public AnimalController(AnimalService animalService) {
        this.animalService = animalService;
    }

    // GET all animals
    @GetMapping
    public List<AnimalModel> getAllAnimals() {
        return animalService.getAllAnimals();
    }

    // GET animal by ID
    @GetMapping("/{id}")
    public AnimalModel getAnimalById(@PathVariable Long id) {
        return animalService.getAnimalById(id);
    }

    // POST create animal
    @PostMapping
    public AnimalModel createAnimal(@RequestBody AnimalModel animal) {
        return animalService.createAnimal(animal);
    }
    @DeleteMapping("/{id}")
    public AnimalModel deleteAnimal(@PathVariable Long id) {
        return animalService.deleteAnimal(id);
    }
}
