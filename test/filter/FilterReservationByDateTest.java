package filter;

import domain.Reservation;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class FilterReservationByDateTest {

    @Test
    public void testAcceptReservationWithLaterDate() {
        FilterReservationByDate filter = new FilterReservationByDate(20241020);
        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
        assertTrue(filter.accept(reservation));
    }

    @Test
    public void testAcceptReservationWithExactDate() {
        FilterReservationByDate filter = new FilterReservationByDate(20241024);
        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
        assertTrue(filter.accept(reservation));
    }

    @Test
    public void testRejectReservationWithEarlierDate() {
        FilterReservationByDate filter = new FilterReservationByDate(20241025);
        Reservation reservation = new Reservation("R1", 20241024, 20241112, "3", "Paul Dinica");
        assertFalse(filter.accept(reservation));
    }
}
