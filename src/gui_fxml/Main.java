package gui_fxml;

import domain.Reservation;
import domain.Car;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import repo.CarsRepositoryDB;
import repo.ReservationRepositoryDB;
import repo.IRepository;
import service.CarServices;
import service.ReservationService;
import service.ReportService;
import validator.CarValidator;
import validator.ReservationValidator;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("main.fxml"));

        IRepository<String, Car> carRepository = new CarsRepositoryDB("jdbc:sqlite:src/identifier.sqlite");
        IRepository<String, Reservation> reservationRepository = new ReservationRepositoryDB("jdbc:sqlite:src/identifier.sqlite");
        
        CarValidator carValidator = new CarValidator();
        ReservationValidator reservationValidator = new ReservationValidator();
        
        CarServices carService = new CarServices(carRepository, reservationRepository, carValidator);
        ReservationService reservationService = new ReservationService(reservationRepository, reservationValidator);
        ReportService reportService = new ReportService(carRepository, reservationRepository);

        Controller controller = new Controller(carService, reservationService, reportService);
        loader.setController(controller);
        
        Scene scene = new Scene(loader.load());
        stage.setScene(scene);
        stage.setTitle("Car Rental Application");
        stage.setMinWidth(700);
        stage.setMinHeight(600);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
