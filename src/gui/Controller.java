package gui;

import domain.Car;
import domain.Reservation;
import filter.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import repo.IRepository;
import repo.RepositoryException;
import repo.CarsRepositoryDB;
import repo.ReservationRepositoryDB;
import service.CarServices;
import service.ReservationService;
import service.ReportService;
import validator.CarValidator;
import validator.ReservationValidator;
import validator.ValidationException;

import java.util.List;
import java.util.Map;

public class Controller {
    @FXML
    private ListView<Car> carsListView;
    @FXML
    private TextField carIdTextField;
    @FXML
    private TextField carBrandTextField;
    @FXML
    private TextField carModelTextField;
    @FXML
    private TextField carColorTextField;
    @FXML
    private TextField carCubicCapacityTextField;
    @FXML
    private TextField carNrOfSeatsTextField;
    @FXML
    private TextField carAvgFuelConsumptionTextField;
    @FXML
    private TextField carPriceTextField;
    @FXML
    private TextField carFilterPriceTextField;
    @FXML
    private TextField carFilterSeatsTextField;
    @FXML
    private ListView<Reservation> reservationsListView;
    @FXML
    private TextField reservationIdTextField;
    @FXML
    private TextField reservationStartDateTextField;
    @FXML
    private TextField reservationEndDateTextField;
    @FXML
    private TextField reservationCarIdTextField;
    @FXML
    private TextField reservationCustomerNameTextField;
    @FXML
    private TextField reservationFilterDateTextField;
    @FXML
    private TextField reservationFilterCustomerTextField;
    @FXML
    private TextField reportCustomerNameTextField;
    @FXML
    private TextField reportCarIdTextField;
    @FXML
    private TextField reportCustomerName2TextField;
    @FXML
    private TextField reportStartDateTextField;
    @FXML
    private TextField reportEndDateTextField;
    @FXML
    private TextField reportMinPriceTextField;
    @FXML
    private TextField reportMaxPriceTextField;
    @FXML
    private TextField reportMaxFuelTextField;
    @FXML
    private TextArea reportResultsTextArea;

    private CarServices carService;
    private ReservationService reservationService;
    private ReportService reportService;
    private ObservableList<Car> carsObservableList;
    private ObservableList<Reservation> reservationsObservableList;

    @FXML
    public void initialize() {
        IRepository<String, Car> carRepository = new CarsRepositoryDB("jdbc:sqlite:src/identifier.sqlite");
        IRepository<String, Reservation> reservationRepository = new ReservationRepositoryDB("jdbc:sqlite:src/identifier.sqlite");
        CarValidator carValidator = new CarValidator();
        ReservationValidator reservationValidator = new ReservationValidator();

        this.carService = new CarServices(carRepository, reservationRepository, carValidator);
        this.reservationService = new ReservationService(reservationRepository, reservationValidator);
        this.reportService = new ReportService(carRepository, reservationRepository);

        carsObservableList = FXCollections.observableArrayList();
        reservationsObservableList = FXCollections.observableArrayList();

        carsListView.setItems(carsObservableList);
        reservationsListView.setItems(reservationsObservableList);

        populateCarsList();
        populateReservationsList();

        carsListViewHandler();
        reservationsListViewHandler();
    }

    private void carsListViewHandler() {
        carsListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                carIdTextField.setText(newValue.getID());
                carBrandTextField.setText(newValue.getBrand());
                carModelTextField.setText(newValue.getModel());
                carColorTextField.setText(newValue.getColor());
                carCubicCapacityTextField.setText(String.valueOf(newValue.getCubicCapacity()));
                carNrOfSeatsTextField.setText(String.valueOf(newValue.getNrOfSeats()));
                carAvgFuelConsumptionTextField.setText(String.valueOf(newValue.getAvgFuelConsumption()));
                carPriceTextField.setText(String.valueOf(newValue.getPrice()));
            }
        });
    }

    private void reservationsListViewHandler() {
        reservationsListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                reservationIdTextField.setText(newValue.getID());
                reservationStartDateTextField.setText(String.valueOf(newValue.getStartDate()));
                reservationEndDateTextField.setText(String.valueOf(newValue.getEndDate()));
                reservationCarIdTextField.setText(newValue.getCarId());
                reservationCustomerNameTextField.setText(newValue.getCustomerName());
            }
        });
    }

    private void populateCarsList() {
        carsObservableList.clear();
        for (Car car : carService.getCars()) {
            carsObservableList.add(car);
        }
    }

    private void populateReservationsList() {
        reservationsObservableList.clear();
        for (Reservation reservation : reservationService.getReservations()) {
            reservationsObservableList.add(reservation);
        }
    }
    @FXML
    public void addCarHandler() {
        try {
            String id = carIdTextField.getText();
            String brand = carBrandTextField.getText();
            String model = carModelTextField.getText();
            String color = carColorTextField.getText();
            int cubicCapacity = Integer.parseInt(carCubicCapacityTextField.getText());
            int nrOfSeats = Integer.parseInt(carNrOfSeatsTextField.getText());
            double avgFuelConsumption = Double.parseDouble(carAvgFuelConsumptionTextField.getText());
            double price = Double.parseDouble(carPriceTextField.getText());

            carService.addCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
            populateCarsList();
        } catch (ValidationException | RepositoryException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    public void updateCarHandler() {
        try {
            String id = carIdTextField.getText();
            String brand = carBrandTextField.getText();
            String model = carModelTextField.getText();
            String color = carColorTextField.getText();
            int cubicCapacity = Integer.parseInt(carCubicCapacityTextField.getText());
            int nrOfSeats = Integer.parseInt(carNrOfSeatsTextField.getText());
            double avgFuelConsumption = Double.parseDouble(carAvgFuelConsumptionTextField.getText());
            double price = Double.parseDouble(carPriceTextField.getText());

            carService.updateCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
            populateCarsList();
        } catch (ValidationException | RepositoryException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    public void deleteCarHandler() {
        String id = carIdTextField.getText();
        carService.deleteCar(id);
        populateCarsList();
        populateReservationsList();
    }

    @FXML
    public void filterCarsByPriceHandler() {
        double maxPrice = Double.parseDouble(carFilterPriceTextField.getText());
        carService.setFilter(new FilterCarByPrice(maxPrice));
        populateCarsList();
    }

    @FXML
    public void filterCarsBySeatsHandler() {
        int minSeats = Integer.parseInt(carFilterSeatsTextField.getText());
        carService.setFilter(new FilterCarBySeats(minSeats));
        populateCarsList();
    }

    @FXML
    public void clearCarFilterHandler() {
        carService.clearFilter();
        populateCarsList();
    }
    @FXML
    public void addReservationHandler() {
        try {
            String id = reservationIdTextField.getText();
            int startDate = Integer.parseInt(reservationStartDateTextField.getText());
            int endDate = Integer.parseInt(reservationEndDateTextField.getText());
            String carId = reservationCarIdTextField.getText();
            String customerName = reservationCustomerNameTextField.getText();

            reservationService.addReservation(id, startDate, endDate, carId, customerName);
            populateReservationsList();
        } catch (ValidationException | RepositoryException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    public void updateReservationHandler() {
        try {
            String id = reservationIdTextField.getText();
            int startDate = Integer.parseInt(reservationStartDateTextField.getText());
            int endDate = Integer.parseInt(reservationEndDateTextField.getText());
            String carId = reservationCarIdTextField.getText();
            String customerName = reservationCustomerNameTextField.getText();

            reservationService.updateReservation(id, startDate, endDate, carId, customerName);
            populateReservationsList();
        } catch (ValidationException | RepositoryException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    public void deleteReservationHandler() {
        String id = reservationIdTextField.getText();
        reservationService.deleteReservation(id);
        populateReservationsList();
    }

    @FXML
    public void filterReservationsByDateHandler() {
        int startDate = Integer.parseInt(reservationFilterDateTextField.getText());
        reservationService.setFilter(new FilterReservationByDate(startDate));
        populateReservationsList();
    }

    @FXML
    public void filterReservationsByCustomerHandler() {
        String customerName = reservationFilterCustomerTextField.getText();
        reservationService.setFilter(new FilterReservationByCustomer(customerName));
        populateReservationsList();
    }

    @FXML
    public void clearReservationFilterHandler() {
        reservationService.clearFilter();
        populateReservationsList();
    }
    @FXML
    public void showCarsRentedByCustomerHandler() {
        String customerName = reportCustomerNameTextField.getText();
        List<Car> cars = reportService.getCarsRentedByCustomer(customerName);

        StringBuilder result = new StringBuilder();
        result.append("Cars rented by ").append(customerName).append(":\n");
        for (Car car : cars) {
            result.append("  - ").append(car.getBrand()).append(" ").append(car.getModel()).append("\n");
        }
        if (cars.isEmpty()) {
            result.append("  No cars found.\n");
        }
        reportResultsTextArea.setText(result.toString());
    }

    @FXML
    public void showCustomersWhoRentedCarHandler() {
        String carId = reportCarIdTextField.getText();
        List<String> customers = reportService.getCustomersWhoRentedCar(carId);

        StringBuilder result = new StringBuilder();
        result.append("Customers who rented car ").append(carId).append(":\n");
        for (String customer : customers) {
            result.append("  - ").append(customer).append("\n");
        }
        if (customers.isEmpty()) {
            result.append("  No customers found.\n");
        }
        reportResultsTextArea.setText(result.toString());
    }

    @FXML
    public void showReservationsByCustomerAndDateHandler() {
        String customerName = reportCustomerName2TextField.getText();
        int startDate = Integer.parseInt(reportStartDateTextField.getText());
        int endDate = Integer.parseInt(reportEndDateTextField.getText());
        List<Reservation> reservations = reportService.getReservationsByCustomerAndDateRange(customerName, startDate, endDate);

        StringBuilder result = new StringBuilder();
        result.append("Reservations for ").append(customerName).append(":\n");
        for (Reservation reservation : reservations) {
            result.append("  - ").append(reservation).append("\n");
        }
        if (reservations.isEmpty()) {
            result.append("  No reservations found.\n");
        }
        reportResultsTextArea.setText(result.toString());
    }

    @FXML
    public void showCarsByPriceRangeHandler() {
        double minPrice = Double.parseDouble(reportMinPriceTextField.getText());
        double maxPrice = Double.parseDouble(reportMaxPriceTextField.getText());
        Map<String, List<Car>> carsByBrand = reportService.getCarsByPriceRangeGroupedByBrand(minPrice, maxPrice);

        StringBuilder result = new StringBuilder();
        result.append("Cars between $").append(minPrice).append(" and $").append(maxPrice).append(":\n");
        for (String brand : carsByBrand.keySet()) {
            result.append("  ").append(brand).append(":\n");
            for (Car car : carsByBrand.get(brand)) {
                result.append("    - ").append(car.getModel()).append(" ($").append(car.getPrice()).append(")\n");
            }
        }
        if (carsByBrand.isEmpty()) {
            result.append("  No cars found.\n");
        }
        reportResultsTextArea.setText(result.toString());
    }

    @FXML
    public void showEconomicalCarsHandler() {
        double maxFuel = Double.parseDouble(reportMaxFuelTextField.getText());
        List<Car> cars = reportService.getEconomicalCarsSortedByPrice(maxFuel);

        StringBuilder result = new StringBuilder();
        result.append("Economical cars (fuel <= ").append(maxFuel).append("):\n");
        for (Car car : cars) {
            result.append("  - ").append(car.getBrand()).append(" ").append(car.getModel());
            result.append(" $").append(car.getPrice()).append(" (").append(car.getAvgFuelConsumption()).append(" L/100km)\n");
        }
        if (cars.isEmpty()) {
            result.append("  No cars found.\n");
        }
        reportResultsTextArea.setText(result.toString());
    }
}
