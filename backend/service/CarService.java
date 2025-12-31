package com.aemacademy.backend.service;

import com.aemacademy.backend.model.Car;
import com.aemacademy.backend.model.FuelEntry;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class CarService {

    private final Map<Long, Car> cars = new HashMap<>();
    private long idCounter = 1;

    public Car createCar(Car car) {
        car.setId(idCounter++);
        cars.put(car.getId(), car);
        return car;
    }

    public List<Car> listCars() {
        return new ArrayList<>(cars.values());
    }

    public void addFuel(Long carId, FuelEntry fuel) {
        Car car = cars.get(carId);
        if (car == null) {
            throw new NoSuchElementException("Car not found");
        }
        car.getFuelEntries().add(fuel);
    }
public Map<String, Double> getStats(Long carId) {
    Car car = cars.get(carId);
    if (car == null) {
        throw new NoSuchElementException("Car not found");
    }

    double totalFuel = 0;
    double totalCost = 0;

    int firstOdometer = -1;
    int lastOdometer = -1;

    for (FuelEntry f : car.getFuelEntries()) {
        totalFuel += f.getLiters();
        totalCost += f.getPrice();

        if (firstOdometer == -1) {
            firstOdometer = f.getOdometer();
        }
        lastOdometer = f.getOdometer();
    }

    double distance = lastOdometer - firstOdometer;
    double avg = distance > 0 ? (totalFuel / distance) * 100 : 0;

    Map<String, Double> stats = new HashMap<>();
    stats.put("totalFuel", totalFuel);
    stats.put("totalCost", totalCost);
    stats.put("averageConsumption", avg);

    return stats;
}
}
