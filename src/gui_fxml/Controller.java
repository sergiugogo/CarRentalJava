package gui_fxml;

import domain.Car;
import domain.Reservation;
import filter.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import service.CarServices;
import service.ReservationService;
import service.ReportService;
import repo.RepositoryException;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public class Controller {
    private CarServices carService;
    private ReservationService reservationService;
    private ReportService reportService;
    private ObservableList<Car> carsObservableList;
    private ObservableList<Reservation> reservationsObservableList;

    @FXML
    private ListView<Car> carsListView;
    @FXML
    private TextField carFilterPriceTextField;
    @FXML
    private TextField carFilterSeatsTextField;
    @FXML
    private ListView<Reservation> reservationsListView;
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

    public Controller(CarServices carService, ReservationService reservationService, ReportService reportService) {
        this.carService = carService;
        this.reservationService = reservationService;
        this.reportService = reportService;
    }

    @FXML
    public void initialize() {
        carsObservableList = FXCollections.observableArrayList();
        reservationsObservableList = FXCollections.observableArrayList();

        carsListView.setItems(carsObservableList);
        reservationsListView.setItems(reservationsObservableList);

        populateCarsList();
        populateReservationsList();
    }

    public void populateCarsList() {
        carsObservableList.clear();
        for (Car car : carService.getCars()) {
            carsObservableList.add(car);
        }
    }

    public void populateReservationsList() {
        reservationsObservableList.clear();
        for (Reservation reservation : reservationService.getReservations()) {
            reservationsObservableList.add(reservation);
        }
    }

    // Car handlers
    @FXML
    void addCarHandler(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addCar.fxml"));
            AddCarController addController = new AddCarController(carService, this);
            loader.setController(addController);

            Stage stage = new Stage();
            stage.setTitle("Add Car");
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error opening add window: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void updateCarHandler(ActionEvent event) {
        Car selectedCar = carsListView.getSelectionModel().getSelectedItem();
        if (selectedCar == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please select a car to update!");
            alert.showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("updateCar.fxml"));
            UpdateCarController updateController = new UpdateCarController(carService, this, selectedCar);
            loader.setController(updateController);

            Stage stage = new Stage();
            stage.setTitle("Update Car");
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error opening update window: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void deleteCarHandler(ActionEvent event) {
        Car selectedCar = carsListView.getSelectionModel().getSelectedItem();
        if (selectedCar == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please select a car to delete!");
            alert.showAndWait();
            return;
        }

        carService.deleteCar(selectedCar.getID());
        populateCarsList();
        populateReservationsList();
    }

    @FXML
    void filterCarsByPriceHandler(ActionEvent event) {
        double maxPrice = Double.parseDouble(carFilterPriceTextField.getText());
        carService.setFilter(new FilterCarByPrice(maxPrice));
        populateCarsList();
    }

    @FXML
    void filterCarsBySeatsHandler(ActionEvent event) {
        int minSeats = Integer.parseInt(carFilterSeatsTextField.getText());
        carService.setFilter(new FilterCarBySeats(minSeats));
        populateCarsList();
    }

    @FXML
    void clearCarFilterHandler(ActionEvent event) {
        carService.clearFilter();
        populateCarsList();
    }

    // Reservation handlers
    @FXML
    void addReservationHandler(ActionEvent event) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("addReservation.fxml"));
            AddReservationController addController = new AddReservationController(reservationService, this);
            loader.setController(addController);

            Stage stage = new Stage();
            stage.setTitle("Add Reservation");
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error opening add window: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void updateReservationHandler(ActionEvent event) {
        Reservation selectedReservation = reservationsListView.getSelectionModel().getSelectedItem();
        if (selectedReservation == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please select a reservation to update!");
            alert.showAndWait();
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("updateReservation.fxml"));
            UpdateReservationController updateController = new UpdateReservationController(reservationService, this, selectedReservation);
            loader.setController(updateController);

            Stage stage = new Stage();
            stage.setTitle("Update Reservation");
            stage.setScene(new Scene(loader.load()));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.showAndWait();
        } catch (IOException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error opening update window: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void deleteReservationHandler(ActionEvent event) {
        Reservation selectedReservation = reservationsListView.getSelectionModel().getSelectedItem();
        if (selectedReservation == null) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please select a reservation to delete!");
            alert.showAndWait();
            return;
        }

        reservationService.deleteReservation(selectedReservation.getID());
        populateReservationsList();
    }

    @FXML
    void filterReservationsByDateHandler(ActionEvent event) {
        int startDate = Integer.parseInt(reservationFilterDateTextField.getText());
        reservationService.setFilter(new FilterReservationByDate(startDate));
        populateReservationsList();
    }

    @FXML
    void filterReservationsByCustomerHandler(ActionEvent event) {
        String customerName = reservationFilterCustomerTextField.getText();
        reservationService.setFilter(new FilterReservationByCustomer(customerName));
        populateReservationsList();
    }

    @FXML
    void clearReservationFilterHandler(ActionEvent event) {
        reservationService.clearFilter();
        populateReservationsList();
    }

    @FXML
    void showCarsRentedByCustomerHandler(ActionEvent event) {
        String customerName = reportCustomerNameTextField.getText().trim();
        List<Car> cars = reportService.getCarsRentedByCustomer(customerName);

        StringBuilder result = new StringBuilder();
        result.append("Cars rented by '").append(customerName).append("':\n");
        for (Car car : cars) {
            result.append("  - ").append(car.getBrand()).append(" ").append(car.getModel()).append("\n");
        }
        if (cars.isEmpty()) {
            result.append("  No cars found.\n");
        }
        reportResultsTextArea.setText(result.toString());
    }

    @FXML
    void showCustomersWhoRentedCarHandler(ActionEvent event) {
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
    void showReservationsByCustomerAndDateHandler(ActionEvent event) {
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
    void showCarsByPriceRangeHandler(ActionEvent event) {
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
    void showEconomicalCarsHandler(ActionEvent event) {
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

    // Undo/Redo handlers for Cars
    @FXML
    void undoCarHandler(ActionEvent event) {
        try {
            if (carService.canUndo()) {
                carService.undo();
                populateCarsList();
                populateReservationsList();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Car operation undone!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Nothing to undo for cars.");
                alert.showAndWait();
            }
        } catch (RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error during undo: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void redoCarHandler(ActionEvent event) {
        try {
            if (carService.canRedo()) {
                carService.redo();
                populateCarsList();
                populateReservationsList();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Car operation redone!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Nothing to redo for cars.");
                alert.showAndWait();
            }
        } catch (RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error during redo: " + e.getMessage());
            alert.showAndWait();
        }
    }

    // Undo/Redo handlers for Reservations
    @FXML
    void undoReservationHandler(ActionEvent event) {
        try {
            if (reservationService.canUndo()) {
                reservationService.undo();
                populateReservationsList();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Reservation operation undone!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Nothing to undo for reservations.");
                alert.showAndWait();
            }
        } catch (RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error during undo: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void redoReservationHandler(ActionEvent event) {
        try {
            if (reservationService.canRedo()) {
                reservationService.redo();
                populateReservationsList();
                Alert alert = new Alert(Alert.AlertType.INFORMATION, "Reservation operation redone!");
                alert.showAndWait();
            } else {
                Alert alert = new Alert(Alert.AlertType.WARNING, "Nothing to redo for reservations.");
                alert.showAndWait();
            }
        } catch (RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error during redo: " + e.getMessage());
            alert.showAndWait();
        }
    }
}
