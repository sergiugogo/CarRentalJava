package filter;

import domain.Reservation;

public class FilterReservationByDate implements AbstractFilter<Reservation> {
    private int minDate;

    public FilterReservationByDate(int minDate) {
        this.minDate = minDate;
    }

    @Override
    public boolean accept(Reservation reservation) {
        return reservation.getStartDate() >= this.minDate;
    }
}
