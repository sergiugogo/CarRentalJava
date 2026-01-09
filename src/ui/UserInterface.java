package ui;

import domain.Car;
import domain.Reservation;
import filter.*;
import repo.RepositoryException;
import service.CarServices;
import service.ReservationService;
import service.ReportService;
import validator.ValidationException;
import java.util.Scanner;
import java.util.List;
import java.util.Map;

public class UserInterface {
    private final CarServices carService;
    private final ReservationService reservationService;
    private final ReportService reportService;
    private final Scanner scanner;

    public UserInterface(CarServices carService, ReservationService reservationService, ReportService reportService) {
        this.scanner = new Scanner(System.in);
        this.carService = carService;
        this.reservationService = reservationService;
        this.reportService = reportService;
    }

    private void showAllCars() {
        this.carService.getCars().forEach(System.out::println);
    }

    private void addCar() {
        try {
            System.out.print("Enter the ID of the car: ");
            String id = this.scanner.next();
            System.out.print("Enter the brand of the car: ");
            String brand = this.scanner.next();
            System.out.print("Enter the model of the car: ");
            String model = this.scanner.next();
            System.out.print("Enter the color of the car: ");
            String color = this.scanner.next();
            System.out.print("Enter the cubic capacity of the car: ");
            int cubicCapacity = this.scanner.nextInt();
            System.out.print("Enter the nr of seats of the car: ");
            int nrOfSeats = this.scanner.nextInt();
            System.out.print("Enter the avg fuel consumption of the car: ");
            double avgFuelConsumption = this.scanner.nextDouble();
            System.out.print("Enter the price of the car: ");
            double price = this.scanner.nextDouble();
            this.scanner.nextLine();
            this.carService.addCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
            System.out.println("Car added successfully!");
        } catch (RepositoryException e) {
            System.err.println("Error: " + e.getCustom_message());
        } catch (ValidationException e) {
            System.err.println("Validation error:\n" + e.getMessage());
        }
    }

    private void updateCar() {
        try {
            System.out.print("Enter the ID of the car: ");
            String id = this.scanner.next();
            System.out.print("Enter the brand of the car: ");
            String brand = this.scanner.next();
            System.out.print("Enter the model of the car: ");
            String model = this.scanner.next();
            System.out.print("Enter the color of the car: ");
            String color = this.scanner.next();
            System.out.print("Enter the cubic capacity of the car: ");
            int cubicCapacity = this.scanner.nextInt();
            System.out.print("Enter the nr of seats of the car: ");
            int nrOfSeats = this.scanner.nextInt();
            System.out.print("Enter the avg fuel consumption of the car: ");
            double avgFuelConsumption = this.scanner.nextDouble();
            System.out.print("Enter the price of the car: ");
            double price = this.scanner.nextDouble();
            this.scanner.nextLine();
            this.carService.updateCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
            System.out.println("Car updated successfully!");
        } catch (RepositoryException e) {
            System.err.println("Error: " + e.getCustom_message());
        } catch (ValidationException e) {
            System.err.println("Validation error:\n" + e.getMessage());
        }
    }

    private void deleteCar() {
        System.out.print("Enter the ID of the car you want to delete: ");
        String id = this.scanner.next();
        this.scanner.nextLine();

        this.carService.deleteCar(id).ifPresentOrElse(
                car -> System.out.println("Car deleted successfully: " + car),
                () -> System.err.println("Error: Car with ID " + id + " does not exist")
        );
    }

    private void filterCars() {
        System.out.println("Filter cars by:");
        System.out.println("1. Maximum price");
        System.out.println("2. Minimum seats");
        System.out.println("3. Clear filter");
        System.out.print("Enter option: ");
        String choice = this.scanner.next();
        this.scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Enter maximum price: ");
                double maxPrice = this.scanner.nextDouble();
                this.scanner.nextLine();
                this.carService.setFilter(new FilterCarByPrice(maxPrice));
                this.showAllCars();
                break;
            case "2":
                System.out.print("Enter minimum number of seats: ");
                int minSeats = this.scanner.nextInt();
                this.scanner.nextLine();
                this.carService.setFilter(new FilterCarBySeats(minSeats));
                this.showAllCars();
                break;
            case "3":
                this.carService.clearFilter();
                break;
        }
    }

    private void showAllReservations() {
        this.reservationService.getReservations().forEach(System.out::println);
    }

    private void addReservation() {
        try {
            System.out.print("Enter the ID of the reservation: ");
            String id = this.scanner.next();
            System.out.print("Enter the start date (year first and then month, day): ");
            int startDate = this.scanner.nextInt();
            System.out.print("Enter the end date (year first and then month, day): ");
            int endDate = this.scanner.nextInt();
            System.out.print("Enter the car ID: ");
            String carId = this.scanner.next();
            this.scanner.nextLine();
            System.out.print("Enter the customer name: ");
            String customerName = this.scanner.nextLine();
            this.reservationService.addReservation(id, startDate, endDate, carId, customerName);
            System.out.println("Reservation added successfully!");
        } catch (RepositoryException e) {
            System.err.println("Error: " + e.getCustom_message());
        } catch (ValidationException e) {
            System.err.println("Validation error:\n" + e.getMessage());
        }
    }

    private void updateReservation() {
        try {
            System.out.print("Enter the ID of the reservation: ");
            String id = this.scanner.next();
            System.out.print("Enter the start date (YYYYMMDD): ");
            int startDate = this.scanner.nextInt();
            System.out.print("Enter the end date (YYYYMMDD): ");
            int endDate = this.scanner.nextInt();
            System.out.print("Enter the car ID: ");
            String carId = this.scanner.next();
            this.scanner.nextLine();
            System.out.print("Enter the customer name: ");
            String customerName = this.scanner.nextLine();
            this.reservationService.updateReservation(id, startDate, endDate, carId, customerName);
            System.out.println("Reservation updated successfully!");
        } catch (RepositoryException e) {
            System.err.println("Error: " + e.getCustom_message());
        } catch (ValidationException e) {
            System.err.println("Validation error:\n" + e.getMessage());
        }
    }

    private void deleteReservation() {
        System.out.print("Enter the ID of the reservation you want to delete: ");
        String id = this.scanner.next();
        this.scanner.nextLine();

        this.reservationService.deleteReservation(id).ifPresentOrElse(
                reservation -> System.out.println("Reservation deleted successfully: " + reservation),
                () -> System.err.println("Error: Reservation with ID " + id + " does not exist")
        );
    }

    private void filterReservations() {
        System.out.println("Filter reservations by:");
        System.out.println("1. Start date");
        System.out.println("2. Customer name");
        System.out.println("3. Clear filter");
        System.out.print("Enter option: ");
        String choice = this.scanner.next();
        this.scanner.nextLine();

        switch (choice) {
            case "1":
                System.out.print("Enter minimum start date (YYYYMMDD): ");
                int startDate = this.scanner.nextInt();
                this.scanner.nextLine();
                this.reservationService.setFilter(new FilterReservationByDate(startDate));
                this.showAllReservations();
                break;
            case "2":
                System.out.print("Enter customer name: ");
                String customerName = this.scanner.nextLine();
                this.reservationService.setFilter(new FilterReservationByCustomer(customerName));
                this.showAllReservations();
                break;
            case "3":
                this.reservationService.clearFilter();
                break;
        }
    }

    private void showMenu() {
        System.out.println("This is the Menu :)");
        System.out.println("1. Add a new car");
        System.out.println("2. Update a car");
        System.out.println("3. Delete a car");
        System.out.println("4. View all cars");
        System.out.println("5. Filter cars");
        System.out.println("6. Add a new reservation");
        System.out.println("7. Update a reservation");
        System.out.println("8. Delete a reservation");
        System.out.println("9. View all reservations");
        System.out.println("10. Filter reservations");
        System.out.println("11. View Reports");
        System.out.println("12. Undo car operation");
        System.out.println("13. Redo car operation");
        System.out.println("14. Undo reservation operation");
        System.out.println("15. Redo reservation operation");
        System.out.println("0. Close the menu");
    }

    private void showReports() {
        System.out.println("\n=== Reports Menu ===");
        System.out.println("1. Cars rented by customer");
        System.out.println("2. Customers who rented a car");
        System.out.println("3. Reservations by customer and date range");
        System.out.println("4. Cars by price range (grouped by brand)");
        System.out.println("5. Economical cars sorted by price");
        System.out.println("0. Back to main menu");
        System.out.print("Enter option: ");

        String choice = this.scanner.nextLine();

        switch (choice) {
            case "1":
                showCarsRentedByCustomer();
                break;
            case "2":
                showCustomersWhoRentedCar();
                break;
            case "3":
                showReservationsByCustomerAndDateRange();
                break;
            case "4":
                showCarsByPriceRangeGroupedByBrand();
                break;
            case "5":
                showEconomicalCarsSortedByPrice();
                break;
            case "0":
                break;
            default:
                System.out.println("Invalid option!");
        }
    }

    private void showCarsRentedByCustomer() {
        System.out.print("Enter customer name: ");
        String customerName = this.scanner.nextLine();

        List<Car> cars = reportService.getCarsRentedByCustomer(customerName);
        System.out.println("\nCars rented by " + customerName + ":");
        cars.forEach(car -> System.out.println("  - " + car.getBrand() + " " + car.getModel() + " (ID: " + car.getID() + ")"));

        if (cars.isEmpty()) {
            System.out.println("  No cars found for this customer.");
        }
    }

    private void showCustomersWhoRentedCar() {
        System.out.print("Enter car ID: ");
        String carId = this.scanner.nextLine();

        List<String> customers = reportService.getCustomersWhoRentedCar(carId);
        System.out.println("\nCustomers who rented car " + carId + ":");
        customers.forEach(customer -> System.out.println("  - " + customer));

        if (customers.isEmpty()) {
            System.out.println("  No customers found for this car.");
        }
    }

    private void showReservationsByCustomerAndDateRange() {
        System.out.print("Enter customer name: ");
        String customerName = this.scanner.nextLine();
        System.out.print("Enter start date (YYYYMMDD): ");
        int startDate = this.scanner.nextInt();
        System.out.print("Enter end date (YYYYMMDD): ");
        int endDate = this.scanner.nextInt();
        this.scanner.nextLine();

        List<Reservation> reservations = reportService.getReservationsByCustomerAndDateRange(customerName, startDate, endDate);
        System.out.println("\nReservations for " + customerName + " between " + startDate + " and " + endDate + ":");
        reservations.forEach(reservation -> System.out.println("  - " + reservation));

        if (reservations.isEmpty()) {
            System.out.println("  No reservations found.");
        }
    }

    private void showCarsByPriceRangeGroupedByBrand() {
        System.out.print("Enter minimum price: ");
        double minPrice = this.scanner.nextDouble();
        System.out.print("Enter maximum price: ");
        double maxPrice = this.scanner.nextDouble();
        this.scanner.nextLine();

        Map<String, List<Car>> carsByBrand = reportService.getCarsByPriceRangeGroupedByBrand(minPrice, maxPrice);
        System.out.println("\nCars between $" + minPrice + " and $" + maxPrice + " grouped by brand:");

        carsByBrand.forEach((brand, cars) -> {
            System.out.println("  " + brand + ":");
            cars.forEach(car -> System.out.println("    - " + car.getModel() + " ($" + car.getPrice() + ")"));
        });

        if (carsByBrand.isEmpty()) {
            System.out.println("  No cars found in this price range.");
        }
    }

    private void showEconomicalCarsSortedByPrice() {
        System.out.print("Enter maximum fuel consumption: ");
        double maxFuel = this.scanner.nextDouble();
        this.scanner.nextLine();

        List<Car> cars = reportService.getEconomicalCarsSortedByPrice(maxFuel);
        System.out.println("\nEconomical cars (fuel ≤ " + maxFuel + " L/100km) sorted by price:");
        cars.forEach(car -> System.out.printf("  - %s %s: $%.2f (Fuel: %.1f L/100km)%n",
                car.getBrand(), car.getModel(), car.getPrice(), car.getAvgFuelConsumption()));

        if (cars.isEmpty()) {
            System.out.println("  No cars found with fuel consumption below " + maxFuel + " L/100km.");
        }
    }

    private void undoCarOperation() {
        try {
            if (carService.canUndo()) {
                carService.undo();
                System.out.println("Car operation undone successfully!");
            } else {
                System.out.println("Nothing to undo for cars.");
            }
        } catch (RepositoryException e) {
            System.err.println("Error during undo: " + e.getCustom_message());
        }
    }

    private void redoCarOperation() {
        try {
            if (carService.canRedo()) {
                carService.redo();
                System.out.println("Car operation redone successfully!");
            } else {
                System.out.println("Nothing to redo for cars.");
            }
        } catch (RepositoryException e) {
            System.err.println("Error during redo: " + e.getCustom_message());
        }
    }

    private void undoReservationOperation() {
        try {
            if (reservationService.canUndo()) {
                reservationService.undo();
                System.out.println("Reservation operation undone successfully!");
            } else {
                System.out.println("Nothing to undo for reservations.");
            }
        } catch (RepositoryException e) {
            System.err.println("Error during undo: " + e.getCustom_message());
        }
    }

    private void redoReservationOperation() {
        try {
            if (reservationService.canRedo()) {
                reservationService.redo();
                System.out.println("Reservation operation redone successfully!");
            } else {
                System.out.println("Nothing to redo for reservations.");
            }
        } catch (RepositoryException e) {
            System.err.println("Error during redo: " + e.getCustom_message());
        }
    }

    public void run() {
        boolean running = true;

        while(running) {
            this.showMenu();
            switch (this.scanner.nextLine()) {
                case "1":
                    this.addCar();
                    break;
                case "2":
                    this.updateCar();
                    break;
                case "3":
                    this.deleteCar();
                    break;
                case "4":
                    this.showAllCars();
                    break;
                case "5":
                    this.filterCars();
                    break;
                case "6":
                    this.addReservation();
                    break;
                case "7":
                    this.updateReservation();
                    break;
                case "8":
                    this.deleteReservation();
                    break;
                case "9":
                    this.showAllReservations();
                    break;
                case "10":
                    this.filterReservations();
                    break;
                case "11":
                    this.showReports();
                    break;
                case "12":
                    this.undoCarOperation();
                    break;
                case "13":
                    this.redoCarOperation();
                    break;
                case "14":
                    this.undoReservationOperation();
                    break;
                case "15":
                    this.redoReservationOperation();
                    break;
                case "0":
                    running = false;
                    break;
            }
        }
    }
}