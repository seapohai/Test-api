package org.example.service;
import org.example.model.OwnerModel;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;
@Service
public class OwnerService {

    @PersistenceContext
    private EntityManager entityManager;

    public List<OwnerModel> getOwners() {
        return entityManager
                .createQuery("SELECT o FROM OwnerModel o", OwnerModel.class)
                .getResultList();
    }
    @Transactional
    public OwnerModel createOwner(OwnerModel owner) {

        if (owner.getName() == null || owner.getName().trim().isEmpty()) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Owner name is required!"
            );
        }

        entityManager.persist(owner);

        return owner;
    }
    public OwnerModel getOwnerId(Long id) {
        OwnerModel owner = entityManager.find(OwnerModel.class, id);

        if (owner == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "Owner not found with ID: " + id
            );
        }

        return owner;
    }
}