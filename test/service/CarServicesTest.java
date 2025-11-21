package service;

import domain.Car;
import filter.FilterCarByPrice;
import filter.FilterCarBySeats;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import repo.MemoryRepository;
import repo.RepositoryException;
import validator.CarValidator;
import validator.ValidationException;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class CarServicesTest {
    private CarServices carServices;

    @BeforeEach
    public void setUp() {
        MemoryRepository<String, Car> repository = new MemoryRepository<>();
        CarValidator validator = new CarValidator();
        carServices = new CarServices(repository, validator);
    }

    @Test
    public void testAddCar() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        Optional<Car> carOpt = carServices.getCarById("1");
        assertTrue(carOpt.isPresent());
        assertEquals("Toyota", carOpt.get().getBrand());
    }

    @Test
    public void testAddCarWithEmptyID() {
        try {
            carServices.addCar("", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Car ID cannot be empty"));
        } catch (RepositoryException e) {
            fail("Wrong exception type");
        }
    }

    @Test
    public void testGetCarById() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        Optional<Car> carOpt = carServices.getCarById("1");
        assertTrue(carOpt.isPresent());
        Car car = carOpt.get();
        assertEquals("1", car.getID());
        assertEquals("Toyota", car.getBrand());
    }

    @Test
    public void testUpdateCar() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        carServices.updateCar("1", "Honda", "Civic", "Blue", 2000, 5, 4.0, 40.0);

        Optional<Car> carOpt = carServices.getCarById("1");
        assertTrue(carOpt.isPresent());
        Car car = carOpt.get();
        assertEquals("Honda", car.getBrand());
        assertEquals("Civic", car.getModel());
    }

    @Test
    public void testDeleteCar() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        Optional<Car> deletedCar = carServices.deleteCar("1");
        assertTrue(deletedCar.isPresent());
        assertEquals("Toyota", deletedCar.get().getBrand());

        Optional<Car> carOpt = carServices.getCarById("1");
        assertFalse(carOpt.isPresent());
    }

    @Test
    public void testGetAllCars() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        carServices.addCar("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);

        Iterable<Car> cars = carServices.getCars();
        int count = 0;
        for (Car car : cars) {
            count++;
        }
        assertEquals(2, count);
    }

    @Test
    public void testFilterByPrice() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        carServices.addCar("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);
        carServices.addCar("3", "BMW", "M4", "Green", 4400, 2, 12.5, 120.0);

        FilterCarByPrice filter = new FilterCarByPrice(30.0);
        carServices.setFilter(filter);

        Iterable<Car> filteredCars = carServices.getCars();
        int count = 0;
        for (Car car : filteredCars) {
            count++;
        }
        assertEquals(1, count);
    }

    @Test
    public void testClearFilter() throws ValidationException, RepositoryException {
        carServices.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        carServices.addCar("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);

        FilterCarByPrice filter = new FilterCarByPrice(30.0);
        carServices.setFilter(filter);

        carServices.clearFilter();

        Iterable<Car> cars = carServices.getCars();
        int count = 0;
        for (Car car : cars) {
            count++;
        }
        assertEquals(2, count);
    }
}
