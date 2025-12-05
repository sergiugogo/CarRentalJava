package main;

import domain.Car;
import domain.Reservation;
import repo.*;
import service.CarServices;
import service.ReservationService;
import service.ReportService;
import ui.UserInterface;
import validator.CarValidator;
import validator.ReservationValidator;
import validator.ValidationException;

import java.io.FileInputStream;
import java.util.Properties;

public class Main {
    public static void main(String[] args) {
        Properties properties = new Properties();
        try (FileInputStream fis = new FileInputStream("src/settings.properties")) {
            properties.load(fis);
        } catch (Exception e) {
            System.err.println("Could not load settings.properties: " + e.getMessage());
            return;
        }

        String repoType = properties.getProperty("Repository", "memory");
        String carsFile = "src/" + properties.getProperty("Cars", "cars.csv");
        String reservationsFile = "src/" + properties.getProperty("Reservations", "reservations.csv");
        String dbLocation = properties.getProperty("Location", "jdbc:sqlite:data/identifier.sqlite");

        CarValidator carValidator = new CarValidator();
        ReservationValidator reservationValidator = new ReservationValidator();

        IRepository<String, Car> carRepository;
        IRepository<String, Reservation> reservationRepository;

        if (repoType.equalsIgnoreCase("database")) {
            carRepository = new CarsRepositoryDB(dbLocation);
            reservationRepository = new ReservationRepositoryDB(dbLocation);
        } else if (repoType.equalsIgnoreCase("binary")) {
            carRepository = new CarBinaryFileRepository(carsFile);
            reservationRepository = new ReservationBinaryFileRepository(reservationsFile);
        } else if (repoType.equalsIgnoreCase("csv")) {
            carRepository = new CasRepositoryTextFile(carsFile);
            reservationRepository = new ReservationCsvFileRepository(reservationsFile);
        } else {
            carRepository = new CarRepository();
            reservationRepository = new ReservationRepository();

            try {
                CarServices tempCarService = new CarServices(carRepository, carValidator);
                ReservationService tempReservationService = new ReservationService(reservationRepository, reservationValidator);

                tempCarService.addCar("1", "Toyota", "Corolla", "Grey", 1800, 5, 3.2, 34);
                tempCarService.addCar("2", "Ford", "Focus", "Red", 1600, 4, 5.6, 23);
                tempCarService.addCar("3", "BMW", "M4", "Green", 4400, 2, 12.5, 120.56);
                tempReservationService.addReservation("R1", 20241024, 20241112, "3", "Paul Dinica");
                tempReservationService.addReservation("R2", 20241113, 20241201, "2", "Daniel David");
            } catch (RepositoryException e) {
                System.err.println("Error: " + e.getCustom_message());
            } catch (ValidationException e) {
                System.err.println("Validation error:\n" + e.getMessage());
            }
        }

        CarServices carService = new CarServices(carRepository, reservationRepository, carValidator);
        ReservationService reservationService = new ReservationService(reservationRepository, reservationValidator);
        ReportService reportService = new ReportService(carRepository, reservationRepository);

        UserInterface ui = new UserInterface(carService, reservationService, reportService);
        ui.run();
    }
}
