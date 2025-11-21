package validator;

import domain.Reservation;

public class ReservationValidator {

    public void validate(Reservation reservation) throws ValidationException {
        String errors = "";

        if (reservation.getID() == null || reservation.getID().trim().isEmpty()) {
            errors += "Reservation ID cannot be empty.\n";
        }

        if (reservation.getStartDate() <= 0) {
            errors += "Start date must be a valid positive number (format: YYYYMMDD).\n";
        }

        if (reservation.getEndDate() <= 0) {
            errors += "End date must be a valid positive number (format: YYYYMMDD).\n";
        }

        if (reservation.getEndDate() < reservation.getStartDate()) {
            errors += "End date must be after or equal to start date.\n";
        }

        if (reservation.getCarId() == null || reservation.getCarId().trim().isEmpty()) {
            errors += "Car ID cannot be empty.\n";
        }

        if (reservation.getCustomerName() == null || reservation.getCustomerName().trim().isEmpty()) {
            errors += "Customer name cannot be empty.\n";
        } else if (reservation.getCustomerName().length() < 3) {
            errors += "Customer name must be at least 3 characters long.\n";
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}
