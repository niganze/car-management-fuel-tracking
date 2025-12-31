📄 car-management/README.md

# Car Management & Fuel Tracking System

## Architecture
- Backend: Spring Boot REST API with in-memory storage
- CLI Client: Standalone Java application using HttpClient

## Backend
Run:


mvn spring-boot:run


Endpoints:
- POST /api/cars
- GET /api/cars
- POST /api/cars/{id}/fuel
- GET /api/cars/{id}/fuel/stats
- GET /servlet/fuel-stats?carId={id}

## CLI Client
Compile:


javac -d out src/main/java/com/aemacademy/cli/Main.java


Run:


java -cp out com.aemacademy.cli.Main create-car --brand Toyota --model Corolla --year 2018

java -cp out com.aemacademy.cli.Main add-fuel --carId 1 --liters 40 --price 52.5 --odometer 45000

java -cp out com.aemacademy.cli.Main fuel-stats --carId 1


## Notes
- No database used (in-memory only)
- No authentication
- Manual servlet implemented as required