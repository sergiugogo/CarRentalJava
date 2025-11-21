package repo;

import domain.Car;
import filter.FilterCarByPrice;
import filter.FilterCarBySeats;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class FilteredRepositoryTest {
    private FilteredRepository<String, Car> repository;

    @BeforeEach
    public void setUp() {
        repository = new FilteredRepository<>();
    }

    @Test
    public void testGetAllWithoutFilter() throws RepositoryException {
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
    public void testGetAllWithPriceFilter() throws RepositoryException {
        Car car1 = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        Car car2 = new Car("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);
        Car car3 = new Car("3", "BMW", "M4", "Green", 4400, 2, 12.5, 120.0);
        repository.add("1", car1);
        repository.add("2", car2);
        repository.add("3", car3);

        FilterCarByPrice filter = new FilterCarByPrice(30.0);
        repository.setFilter(filter);

        Iterable<Car> filtered = repository.getAll();
        int count = 0;
        for (Car car : filtered) {
            count++;
            assertEquals("2", car.getID());
        }
        assertEquals(1, count);
    }

    @Test
    public void testGetAllWithSeatsFilter() throws RepositoryException {
        Car car1 = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        Car car2 = new Car("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);
        Car car3 = new Car("3", "BMW", "M4", "Green", 4400, 2, 12.5, 120.0);
        repository.add("1", car1);
        repository.add("2", car2);
        repository.add("3", car3);

        FilterCarBySeats filter = new FilterCarBySeats(4);
        repository.setFilter(filter);

        Iterable<Car> filtered = repository.getAll();
        int count = 0;
        for (Car car : filtered) {
            count++;
            assertTrue(car.getNrOfSeats() >= 4);
        }
        assertEquals(2, count);
    }

    @Test
    public void testGetFilter() {
        FilterCarByPrice filter = new FilterCarByPrice(30.0);
        repository.setFilter(filter);

        assertEquals(filter, repository.getFilter());
    }

    @Test
    public void testSetFilterToNull() throws RepositoryException {
        Car car1 = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        Car car2 = new Car("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23.0);
        repository.add("1", car1);
        repository.add("2", car2);

        repository.setFilter(null);

        Iterable<Car> all = repository.getAll();
        int count = 0;
        for (Car car : all) {
            count++;
        }
        assertEquals(2, count);
    }
}
