package service;

import domain.Car;
import filter.AbstractFilter;
import repo.IRepository;
import repo.RepositoryException;
import validator.CarValidator;
import validator.ValidationException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class CarServices {
    private IRepository<String, Car> repo;
    private CarValidator validator;
    private AbstractFilter<Car> filter;

    public CarServices(IRepository<String, Car> repo, CarValidator validator) {
        this.repo = repo;
        this.validator = validator;
        this.filter = null;
    }

    public void addCar(String id, String brand, String model, String color, int cubicCapacity, int nrOfSeats, double avgFuelConsumption, double price) throws ValidationException, RepositoryException {
        Car car = new Car(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
        this.validator.validate(car);
        this.repo.add(id, car);
    }

    public Iterable<Car> getCars() {
        if (this.filter == null) {
            return this.repo.getAll();
        }

        return StreamSupport.stream(this.repo.getAll().spliterator(), false)
                .filter(car -> this.filter.accept(car))
                .collect(Collectors.toList());
    }

    public Optional<Car> getCarById(String id) {
        return this.repo.findById(id);
    }

    public void updateCar(String id, String brand, String model, String color, int cubicCapacity, int nrOfSeats, double avgFuelConsumption, double price) throws ValidationException, RepositoryException {
        Car car = new Car(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
        this.validator.validate(car);
        this.repo.modify(id, car);
    }

    public Optional<Car> deleteCar(String id) {
        return this.repo.delete(id);
    }

    public void setFilter(AbstractFilter<Car> filter) {
        this.filter = filter;
    }

    public void clearFilter() {
        this.filter = null;
    }
}
