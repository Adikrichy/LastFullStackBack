package com.example.demo.controller;

import com.example.demo.dto.CarDTO;
import com.example.demo.model.Car;
import com.example.demo.model.Owner;
import com.example.demo.service.CarService;
import com.example.demo.service.OwnerService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService carService;
    private final OwnerService ownerService;

    public CarController(CarService carService, OwnerService ownerService) {
        this.carService = carService;
        this.ownerService = ownerService;
    }

    @GetMapping
    public List<Car> getAll() {
        return carService.getAll();
    }

    @GetMapping("/{id}")
    public Car getById(@PathVariable Long id) {
        return carService.getById(id);
    }

    @PostMapping
    public ResponseEntity<Car> create(@Valid @RequestBody CarDTO dto) {
        Owner owner = dto.getOwnerId() != null ? ownerService.getById(dto.getOwnerId()) : null;

        Car car = new Car(
                dto.getBrand(),
                dto.getModel(),
                dto.getYear(),
                dto.getColor(),
                dto.getRegisterNumber(),
                dto.getPrice(),
                owner
        );

        Car saved = carService.save(car);
        return ResponseEntity.created(URI.create("/api/cars/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public Car update(@PathVariable Long id, @Valid @RequestBody CarDTO dto) {
        Owner owner = dto.getOwnerId() != null ? ownerService.getById(dto.getOwnerId()) : null;

        Car updated = new Car(
                dto.getBrand(),
                dto.getModel(),
                dto.getYear(),
                dto.getColor(),
                dto.getRegisterNumber(),
                dto.getPrice(),
                owner
        );

        return carService.update(id, updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
