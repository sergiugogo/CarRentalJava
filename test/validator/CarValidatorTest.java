package validator;

import domain.Car;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class CarValidatorTest {
    private CarValidator validator;

    @BeforeEach
    public void setUp() {
        validator = new CarValidator();
    }

    @Test
    public void testValidCar() {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        try {
            validator.validate(car);
        } catch (ValidationException e) {
            fail("Valid car should not throw exception");
        }
    }

    @Test
    public void testCarWithEmptyID() {
        Car car = new Car("", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Car ID cannot be empty"));
        }
    }

    @Test
    public void testCarWithInvalidID() {
        Car car = new Car("abc", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Car ID must be a valid number"));
        }
    }

    @Test
    public void testCarWithEmptyBrand() {
        Car car = new Car("1", "", "Corolla", "Grey", 1800, 5, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Car brand cannot be empty"));
        }
    }

    @Test
    public void testCarWithEmptyModel() {
        Car car = new Car("1", "Toyota", "", "Grey", 1800, 5, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Car model cannot be empty"));
        }
    }

    @Test
    public void testCarWithNegativeCubicCapacity() {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", -1800, 5, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Cubic capacity must be greater than 0"));
        }
    }

    @Test
    public void testCarWithTooFewSeats() {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 1, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Number of seats must be between 2 and 9"));
        }
    }

    @Test
    public void testCarWithTooManySeats() {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 10, 3.2, 34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Number of seats must be between 2 and 9"));
        }
    }

    @Test
    public void testCarWithNegativePrice() {
        Car car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, -34.0);

        try {
            validator.validate(car);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Price must be greater than 0"));
        }
    }
}
