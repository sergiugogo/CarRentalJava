package filter;

import domain.Reservation;

public class FilterReservationByCustomer implements AbstractFilter<Reservation> {
    private String name;

    public FilterReservationByCustomer(String name) {
        this.name = name;
    }

    @Override
    public boolean accept(Reservation reservation) {
        if (this.name == null || this.name.isEmpty()) {
            return true;
        }
        return reservation.getCustomerName().toLowerCase().contains(this.name.toLowerCase());
    }
}
