package filter;

import domain.Reservation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FilterReservationByCustomerTest {

    @Test
    public void testAcceptReservationWithMatchingName() {
        FilterReservationByCustomer filter = new FilterReservationByCustomer("Paul");

        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");

        assertTrue(filter.accept(reservation));
    }

    @Test
    public void testAcceptReservationCaseInsensitive() {
        FilterReservationByCustomer filter = new FilterReservationByCustomer("paul");
        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
        assertTrue(filter.accept(reservation));
    }

    @Test
    public void testRejectReservationWithNonMatchingName() {
        FilterReservationByCustomer filter = new FilterReservationByCustomer("John");
        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
        assertFalse(filter.accept(reservation));
    }

    @Test
    public void testAcceptAllReservationsWithEmptyFilter() {
        FilterReservationByCustomer filter = new FilterReservationByCustomer("");
        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
        assertTrue(filter.accept(reservation));
    }
}
