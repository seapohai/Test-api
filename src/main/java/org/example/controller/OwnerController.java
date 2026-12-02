package org.example.controller;

import org.example.model.OwnerModel;
import org.example.service.OwnerService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @PostMapping
    public OwnerModel createOwner(@RequestBody OwnerModel owner) {
        return ownerService.createOwner(owner);
    }
}