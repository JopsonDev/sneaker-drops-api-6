package com.pluralsight.sneakerdrops.sneakerdrops.controllers;


import com.pluralsight.sneakerdrops.sneakerdrops.models.Sneaker;
import com.pluralsight.sneakerdrops.sneakerdrops.service.SneakerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@RestController
@RequestMapping("/api/sneakers")
@CrossOrigin
public class SneakerController {


    private final SneakerService sneakerService;

    public SneakerController(SneakerService sneakerService) {
        this.sneakerService = sneakerService;
    }

    @GetMapping
    @PreAuthorize("permitAll()")
    public List<Sneaker> getAll(@RequestParam(required = false) Integer year,
                             @RequestParam(required = false) String model,
                                @RequestParam(required = false) String brand,
                             @RequestParam(required = false) Double minPrice,
                                @RequestParam(required = false) Double maxPrice,
                             @RequestParam(required = false) String sort){
        return sneakerService.search(year, model, brand, minPrice, maxPrice, sort);
    }

    @GetMapping("/{id}")
    public Sneaker findById(@PathVariable long id){
        Sneaker sneaker = sneakerService.byId(id);
        if(sneaker == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id: " + id);
        }
        return sneaker;
    }

    @GetMapping("/count")
    public long count(){
        return sneakerService.count();
    }

    @PostMapping
    @PreAuthorize("isAuthenticated()")
    public ResponseEntity<Sneaker> createSneaker(@RequestBody Sneaker sneaker){
        Sneaker saveSneaker = sneakerService.createSneaker(sneaker);
        return ResponseEntity.status(HttpStatus.CREATED).body(saveSneaker);
    }

    @PutMapping("/{id}")
    @PreAuthorize("isAuthenticated()")
    public Sneaker updateSneaker(@PathVariable long id, @RequestBody Sneaker sneaker){
        Sneaker updatedSneaker = sneakerService.updateSneaker(id, sneaker);
        if(updatedSneaker == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id: " + id);
        }
        return updatedSneaker;
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<Void> delete(@PathVariable long id){
        if(sneakerService.byId(id) == null){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "No sneaker with id: " + id);
        }
        sneakerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
