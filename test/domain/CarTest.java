package domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class CarTest {
    private Car car;

    @BeforeEach
    public void setUp() {
        car = new Car("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34.0);
    }

    @Test
    public void testGetID() {
        assertEquals("1", car.getID());
    }

    @Test
    public void testSetID() {
        car.setID("2");
        assertEquals("2", car.getID());
    }

    @Test
    public void testGetBrand() {
        assertEquals("Toyota", car.getBrand());
    }

    @Test
    public void testSetBrand() {
        car.setBrand("Honda");
        assertEquals("Honda", car.getBrand());
    }

    @Test
    public void testGetModel() {
        assertEquals("Corolla", car.getModel());
    }

    @Test
    public void testSetModel() {
        car.setModel("Civic");
        assertEquals("Civic", car.getModel());
    }

    @Test
    public void testGetColor() {
        assertEquals("Grey", car.getColor());
    }

    @Test
    public void testSetColor() {
        car.setColor("Blue");
        assertEquals("Blue", car.getColor());
    }

    @Test
    public void testGetCubicCapacity() {
        assertEquals(1800, car.getCubicCapacity());
    }

    @Test
    public void testSetCubicCapacity() {
        car.setCubicCapacity(2000);
        assertEquals(2000, car.getCubicCapacity());
    }

    @Test
    public void testGetNrOfSeats() {
        assertEquals(5, car.getNrOfSeats());
    }

    @Test
    public void testSetNrOfSeats() {
        car.setNrOfSeats(7);
        assertEquals(7, car.getNrOfSeats());
    }

    @Test
    public void testGetAvgFuelConsumption() {
        assertEquals(3.2, car.getAvgFuelConsumption(), 0.001);
    }

    @Test
    public void testSetAvgFuelConsumption() {
        car.setAvgFuelConsumption(4.5);
        assertEquals(4.5, car.getAvgFuelConsumption(), 0.001);
    }

    @Test
    public void testGetPrice() {
        assertEquals(34.0, car.getPrice(), 0.001);
    }

    @Test
    public void testSetPrice() {
        car.setPrice(45.5);
        assertEquals(45.5, car.getPrice(), 0.001);
    }

    @Test
    public void testToString() {
        String expected = "1 Toyota Corolla Grey 1800 5 3.2 34.0";
        assertEquals(expected, car.toString());
    }
}
