package filter;

import domain.Car;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FilterCarByPriceTest {

    @Test
    public void testAcceptCarWithLowerPrice() {
        FilterCarByPrice filter = new FilterCarByPrice(50.0);
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        assertTrue(filter.accept(car));
    }

    @Test
    public void testAcceptCarWithExactPrice() {
        FilterCarByPrice filter = new FilterCarByPrice(34.0);
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
        assertTrue(filter.accept(car));
    }

    @Test
    public void testRejectCarWithHigherPrice() {
        FilterCarByPrice filter = new FilterCarByPrice(30.0);

        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        assertFalse(filter.accept(car));
    }
}
