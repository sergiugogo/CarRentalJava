package validator;

import domain.Reservation;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ReservationValidatorTest {
    private ReservationValidator validator;

    @BeforeEach
    public void setUp() {
        validator = new ReservationValidator();
    }

    @Test
    public void testValidReservation() {
        Reservation reservation = new Reservation("1", 20241024, 20241112, "3", "Paul Dinica");

        try {
            validator.validate(reservation);
        } catch (ValidationException e) {
            fail("Valid reservation should not throw exception");
        }
    }

    @Test
    public void testReservationWithEmptyID() {
        Reservation reservation = new Reservation("", 20241024, 20241112, "3", "Paul Dinica");

        try {
            validator.validate(reservation);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Reservation ID cannot be empty"));
        }
    }

    @Test
    public void testReservationWithNegativeStartDate() {
        Reservation reservation = new Reservation("1", -20241024, 20241112, "3", "Paul Dinica");

        try {
            validator.validate(reservation);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Start date must be a valid positive number"));
        }
    }

    @Test
    public void testReservationWithEndDateBeforeStartDate() {
        Reservation reservation = new Reservation("1", 20241112, 20241024, "3", "Paul Dinica");

        try {
            validator.validate(reservation);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("End date must be after or equal to start date"));
        }
    }

    @Test
    public void testReservationWithEmptyCarId() {
        Reservation reservation = new Reservation("1", 20241024, 20241112, "", "Paul Dinica");

        try {
            validator.validate(reservation);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Car ID cannot be empty"));
        }
    }

    @Test
    public void testReservationWithEmptyCustomerName() {
        Reservation reservation = new Reservation("1", 20241024, 20241112, "3", "");

        try {
            validator.validate(reservation);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Customer name cannot be empty"));
        }
    }

    @Test
    public void testReservationWithShortCustomerName() {
        Reservation reservation = new Reservation("1", 20241024, 20241112, "3", "AB");
        try {
            validator.validate(reservation);
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Customer name must be at least 3 characters long"));
        }
    }
}
