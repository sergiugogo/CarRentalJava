package validator;

import domain.Car;

public class CarValidator {

    public void validate(Car car) throws ValidationException {
        String errors = "";

        if (car.getID() == null || car.getID().trim().isEmpty()) {
            errors += "Car ID cannot be empty.\n";
        } else {
            try {
                int idValue = Integer.parseInt(car.getID().trim());
                if (idValue <= 0) {
                    errors += "Car ID must be a positive number.\n";
                }
            } catch (NumberFormatException e) {
                errors += "Car ID must be a valid number.\n";
            }
        }

        if (car.getBrand() == null || car.getBrand().trim().isEmpty()) {
            errors += "Car brand cannot be empty.\n";
        }

        if (car.getModel() == null || car.getModel().trim().isEmpty()) {
            errors += "Car model cannot be empty.\n";
        }

        if (car.getColor() == null || car.getColor().trim().isEmpty()) {
            errors += "Car color cannot be empty.\n";
        }

        if (car.getCubicCapacity() <= 0) {
            errors += "Cubic capacity must be greater than 0.\n";
        }

        if (car.getNrOfSeats() < 2 || car.getNrOfSeats() > 9) {
            errors += "Number of seats must be between 2 and 9.\n";
        }

        if (car.getAvgFuelConsumption() <= 0) {
            errors += "Average fuel consumption must be greater than 0.\n";
        }

        if (car.getPrice() <= 0) {
            errors += "Price must be greater than 0.\n";
        }

        if (!errors.isEmpty()) {
            throw new ValidationException(errors);
        }
    }
}
