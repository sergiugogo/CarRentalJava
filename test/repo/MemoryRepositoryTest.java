package repo;

import domain.Car;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class MemoryRepositoryTest {
    private MemoryRepository<String, Car> repository;

    @BeforeEach
    public void setUp() {
        repository = new MemoryRepository<>();
    }

    @Test
    public void testAddCar() throws RepositoryException {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        repository.add("1", car);

        Optional<Car> found = repository.findById("1");
        assertTrue(found.isPresent());
        assertEquals("Toyota", found.get().getBrand());
    }

    @Test
    public void testAddDuplicateCar() throws RepositoryException {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        repository.add("1", car);

        try {
            repository.add("1", car);
            fail("Should have thrown RepositoryException");
        } catch (RepositoryException e) {
            assertTrue(e.getCustom_message().contains("already exists"));
        }
    }

    @Test
    public void testDeleteCar() throws RepositoryException {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        repository.add("1", car);

        Optional<Car> deleted = repository.delete("1");
        assertTrue(deleted.isPresent());
        assertEquals("Toyota", deleted.get().getBrand());

        Optional<Car> found = repository.findById("1");
        assertFalse(found.isPresent());
    }

    @Test
    public void testModifyCar() throws RepositoryException {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        repository.add("1", car);

        Car updatedCar = new Car("1", "Honda", "Civic", "Blue", 2000, 5, 4.0, 40.0);
        repository.modify("1", updatedCar);

        Optional<Car> found = repository.findById("1");
        assertTrue(found.isPresent());
        assertEquals("Honda", found.get().getBrand());
        assertEquals("Civic", found.get().getModel());
    }

    @Test
    public void testFindById() throws RepositoryException {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        repository.add("1", car);

        Optional<Car> found = repository.findById("1");
        assertTrue(found.isPresent());
        assertEquals("1", found.get().getID());
        assertEquals("Toyota", found.get().getBrand());
    }

    @Test
    public void testGetAll() throws RepositoryException {
        Car car1 = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        Car car2 = new Car("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);
        repository.add("1", car1);
        repository.add("2", car2);
        Iterable<Car> all = repository.getAll();
        int count = 0;
        for (Car car : all) {
            count++;
        }
        assertEquals(2, count);
    }

    @Test
    public void testGetAllEmpty() {
        Iterable<Car> all = repository.getAll();

        int count = 0;
        for (Car car : all) {
            count++;
        }
        assertEquals(0, count);
    }
}
