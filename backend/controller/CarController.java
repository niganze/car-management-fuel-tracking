package com.aemacademy.backend.controller;

import com.aemacademy.backend.model.Car;
import com.aemacademy.backend.model.FuelEntry;
import com.aemacademy.backend.service.CarService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

@RestController
@RequestMapping("/api/cars")
public class CarController {

    private final CarService service;

    public CarController(CarService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Car> createCar(@RequestBody Car car) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.createCar(car));
    }

    @GetMapping
    public List<Car> listCars() {
        return service.listCars();
    }

    @PostMapping("/{id}/fuel")
    public ResponseEntity<Void> addFuel(@PathVariable Long id,
                                        @RequestBody FuelEntry fuel) {
        service.addFuel(id, fuel);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}/fuel/stats")
    public Map<String, Double> getStats(@PathVariable Long id) {
        return service.getStats(id);
    }
}
@ExceptionHandler(NoSuchElementException.class)
public ResponseEntity<String> handleNotFound(NoSuchElementException ex) {
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body(ex.getMessage());
}
