package com.example.demo.controller;

import com.example.demo.dto.OwnerDTO;
import com.example.demo.model.Owner;
import com.example.demo.service.OwnerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/owners")
public class OwnerController {
    private final OwnerService service;
    public OwnerController(OwnerService service) { this.service = service; }

    @GetMapping
    public List<Owner> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public Owner getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public ResponseEntity<Owner> create(@Valid @RequestBody OwnerDTO dto) {
        Owner owner = new Owner(dto.getName(), dto.getEmail());
        Owner saved = service.save(owner);
        return ResponseEntity.created(URI.create("/api/owners/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Owner update(@PathVariable Long id, @Valid @RequestBody OwnerDTO dto) {
        Owner updated = new Owner(dto.getName(), dto.getEmail());
        return service.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
