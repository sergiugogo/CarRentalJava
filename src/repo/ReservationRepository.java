package repo;

import domain.Reservation;
import java.util.ArrayList;
import java.util.List;

public class ReservationRepository extends MemoryRepository<String, Reservation> {

    public List<Reservation> findByCarId(String carId) {
        List<Reservation> result = new ArrayList<>();
        for(Reservation res : this.getAll()) {
            if(res.getCarId().equals(carId)) {
                result.add(res);
            }
        }
        return result;
    }

    public List<Reservation> findByCustomer(String customerName) {
        List<Reservation> result = new ArrayList<>();
        for(Reservation res : this.getAll()) {
            if(res.getCustomerName().toLowerCase().contains(customerName.toLowerCase()))
                result.add(res);
        }
        return result;
    }

    public List<Reservation> findActiveReservations(int currentDate) {
        List<Reservation> result = new ArrayList<>();
        for(Reservation res : this.getAll()) {
            if(res.getStartDate() <= currentDate && res.getEndDate() >= currentDate) {
                result.add(res);
            }
        }
        return result;
    }
}
