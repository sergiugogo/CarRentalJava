package filter;

import domain.Car;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FilterCarBySeatsTest {

    @Test
    public void testAcceptCarWithMoreSeats() {
        FilterCarBySeats filter = new FilterCarBySeats(4);

        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        assertTrue(filter.accept(car));
    }

    @Test
    public void testAcceptCarWithExactSeats() {
        FilterCarBySeats filter = new FilterCarBySeats(5);

        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        assertTrue(filter.accept(car));
    }

    @Test
    public void testRejectCarWithFewerSeats() {
        FilterCarBySeats filter = new FilterCarBySeats(6);
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        assertFalse(filter.accept(car));
    }
}
