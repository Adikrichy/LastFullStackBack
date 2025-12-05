package com.example.demo.service;

import com.example.demo.model.Car;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.repository.CarRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarService {
    private final CarRepository repo;

    public CarService(CarRepository repo) {
        this.repo = repo;
    }

    public List<Car> getAll() {
        return repo.findAll();
    }

    public Car getById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Car", id));
    }

    public Car save(Car c) {
        return repo.save(c);
    }

    public Car update(Long id, Car updated) {
        return repo.findById(id).map(c -> {
            c.setBrand(updated.getBrand());
            c.setModel(updated.getModel());
            c.setYear(updated.getYear());
            c.setColor(updated.getColor());
            c.setRegisterNumber(updated.getRegisterNumber());
            c.setPrice(updated.getPrice());
            c.setOwner(updated.getOwner());
            return repo.save(c);
        }).orElseThrow(() -> new ResourceNotFoundException("Car", id));
    }

    public void delete(Long id) {
        if (!repo.existsById(id))
            throw new ResourceNotFoundException("Car", id);

        repo.deleteById(id);
    }
}
