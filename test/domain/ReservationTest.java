package domain;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ReservationTest {
    private Reservation reservation;

    @BeforeEach
    public void setUp() {
        reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
    }

    @Test
    public void testGetID() {
        assertEquals("R1", reservation.getID());
    }

    @Test
    public void testSetID() {
        reservation.setID("R2");
        assertEquals("R2", reservation.getID());
    }

    @Test
    public void testGetStartDate() {
        assertEquals(20241024, reservation.getStartDate());
    }

    @Test
    public void testSetStartDate() {
        reservation.setStartDate(20241101);
        assertEquals(20241101, reservation.getStartDate());
    }

    @Test
    public void testGetEndDate() {
        assertEquals(20241112, reservation.getEndDate());
    }

    @Test
    public void testSetEndDate() {
        reservation.setEndDate(20241120);
        assertEquals(20241120, reservation.getEndDate());
    }

    @Test
    public void testGetCarId() {
        assertEquals("3", reservation.getCarId());
    }

    @Test
    public void testSetCarId() {
        reservation.setCarId("5");
        assertEquals("5", reservation.getCarId());
    }

    @Test
    public void testGetCustomerName() {
        assertEquals("Paul Dinica", reservation.getCustomerName());
    }

    @Test
    public void testSetCustomerName() {
        reservation.setCustomerName("John Doe");
        assertEquals("John Doe", reservation.getCustomerName());
    }

    @Test
    public void testToString() {
        String expected = "R1 20241024 20241112 3 Paul Dinica";
        assertEquals(expected, reservation.toString());
    }
}
