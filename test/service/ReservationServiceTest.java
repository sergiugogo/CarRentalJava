package service;

import domain.Reservation;
import filter.FilterReservationByCustomer;
import filter.FilterReservationByDate;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import repo.MemoryRepository;
import repo.RepositoryException;
import validator.ReservationValidator;
import validator.ValidationException;

import static org.junit.jupiter.api.Assertions.*;

public class ReservationServiceTest {
    private ReservationService reservationService;

    @BeforeEach
    public void setUp() {
        MemoryRepository<String, Reservation> repository = new MemoryRepository<>();
        ReservationValidator validator = new ReservationValidator();
        reservationService = new ReservationService(repository, validator);
    }

    @Test
    public void testAddReservation() throws ValidationException, RepositoryException {
        reservationService.addReservation("R1", 20241024, 20241112, "3", "Paul Dinica");

        Reservation reservation = reservationService.getReservationById("R1");
        assertEquals("Paul Dinica", reservation.getCustomerName());
    }

    @Test
    public void testAddReservationWithEmptyID() {
        try {
            reservationService.addReservation("", 20241024, 20241112, "3", "Paul Dinica");
            fail("Should have thrown ValidationException");
        } catch (ValidationException e) {
            assertTrue(e.getMessage().contains("Reservation ID cannot be empty"));
        } catch (RepositoryException e) {
            fail("Wrong exception type");
        }
    }

    @Test
    public void testGetReservationById() throws ValidationException, RepositoryException {
        reservationService.addReservation("R1", 20241024, 20241112, "3", "Paul Dinica");

        Reservation reservation = reservationService.getReservationById("R1");
        assertEquals("R1", reservation.getID());
        assertEquals("Paul Dinica", reservation.getCustomerName());
    }

    @Test
    public void testUpdateReservation() throws ValidationException, RepositoryException {
        reservationService.addReservation("R9", 20241024, 20241112, "3", "Paul Dinica");

        reservationService.updateReservation("R9", 20241101, 20241120, "5", "John Doe");

        Reservation reservation = reservationService.getReservationById("R9");
        assertEquals("John Doe", reservation.getCustomerName());
        assertEquals(20241101, reservation.getStartDate());
    }

    @Test
    public void testDeleteReservation() throws ValidationException, RepositoryException {
        reservationService.addReservation("R8", 20241024, 20241112, "3", "Paul Dinica");

        reservationService.deleteReservation("R8");

        try {
            reservationService.getReservationById("R8");
            fail("Should have thrown RepositoryException");
        } catch (RepositoryException e) {
            assertTrue(e.getCustom_message().contains("does not exist"));
        }
    }

    @Test
    public void testGetAllReservations() throws ValidationException, RepositoryException {
        reservationService.addReservation("R10", 20241024, 20241112, "3", "Paul Dinica");
        reservationService.addReservation("R12", 20241113, 20241201, "2", "Daniel David");

        Iterable<Reservation> reservations = reservationService.getReservations();
        int count = 0;
        for (Reservation reservation : reservations) {
            count++;
        }
        assertEquals(2, count);
    }

    @Test
    public void testFilterByCustomer() throws ValidationException, RepositoryException {
        // Add three reservations
        reservationService.addReservation("R14", 20241024, 20241112, "3", "Paul Dinica");
        reservationService.addReservation("R28", 20241113, 20241201, "2", "Daniel David");
        reservationService.addReservation("R39", 20241115, 20241130, "1", "Paul Smith");

        FilterReservationByCustomer filter = new FilterReservationByCustomer("Paul");
        reservationService.setFilter(filter);


        Iterable<Reservation> filteredReservations = reservationService.getReservations();
        int count = 0;
        for (Reservation reservation : filteredReservations) {
            count++;
            assertTrue(reservation.getCustomerName().contains("Paul"));
        }
        assertEquals(2, count);
    }
}
