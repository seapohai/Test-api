
package org.example.service;
import org.example.dto.request.AnimalRequest;
import org.example.model.OwnerModel;

import org.example.model.AnimalModel;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@Service
public class AnimalService {

    @PersistenceContext
    private EntityManager entityManager;

    // GET: Get all animals
    @Transactional(readOnly = true)
    public List<AnimalModel> getAllAnimals() {

        return entityManager
                .createQuery("SELECT a FROM AnimalModel a", AnimalModel.class)
                .getResultList();
    }

    // GET: Get animal by ID
    @Transactional(readOnly = true)
    public AnimalModel getAnimalById(Long id) {

        AnimalModel animal = entityManager.find(AnimalModel.class, id);

        if (animal == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Animal with ID " + id + " not found"
            );
        }

        return animal;
    }

    // POST: Create animal
    @Transactional
    public AnimalModel createAnimal(AnimalRequest request) {

        // Convert DTO to Entity
        AnimalModel animal = new AnimalModel();

        animal.setName(request.getName());
        animal.setAge(request.getAge());
        animal.setType(request.getType());
        animal.setColor(request.getColor());
        animal.setGender(request.getGender());
        animal.setWeight(request.getWeight());

        // Find existing owner
        if (request.getOwner() != null &&
                request.getOwner().getId() != null) {

            OwnerModel owner = entityManager.find(
                    OwnerModel.class,
                    request.getOwner().getId()
            );

            if (owner == null) {
                throw new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Owner not found"
                );
            }

            animal.setOwner(owner);
        }

        // Save entity
        entityManager.persist(animal);

        return animal;
    }
    // DELETE: Delete animal by ID
    @Transactional
    public AnimalModel deleteAnimal(Long id) {

        AnimalModel animal = entityManager.find(AnimalModel.class, id);

        if (animal == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Animal with ID " + id + " not found"
            );
        }

        entityManager.remove(animal);

        return animal;
    }
}
