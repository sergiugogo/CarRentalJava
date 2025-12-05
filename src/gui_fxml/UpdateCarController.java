package gui_fxml;

import domain.Car;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import repo.RepositoryException;
import service.CarServices;
import validator.ValidationException;

public class UpdateCarController {
    private CarServices carService;
    private Controller parentController;
    private Car car;

    @FXML
    private TextField idTextField;
    @FXML
    private TextField brandTextField;
    @FXML
    private TextField modelTextField;
    @FXML
    private TextField colorTextField;
    @FXML
    private TextField cubicCapacityTextField;
    @FXML
    private TextField nrOfSeatsTextField;
    @FXML
    private TextField avgFuelConsumptionTextField;
    @FXML
    private TextField priceTextField;
    @FXML
    private Button saveButton;
    @FXML
    private Button cancelButton;

    public UpdateCarController(CarServices carService, Controller parentController, Car car) {
        this.carService = carService;
        this.parentController = parentController;
        this.car = car;
    }

    @FXML
    public void initialize() {
        idTextField.setText(car.getID());
        brandTextField.setText(car.getBrand());
        modelTextField.setText(car.getModel());
        colorTextField.setText(car.getColor());
        cubicCapacityTextField.setText(String.valueOf(car.getCubicCapacity()));
        nrOfSeatsTextField.setText(String.valueOf(car.getNrOfSeats()));
        avgFuelConsumptionTextField.setText(String.valueOf(car.getAvgFuelConsumption()));
        priceTextField.setText(String.valueOf(car.getPrice()));
    }

    @FXML
    void saveButtonHandler(ActionEvent event) {
        try {
            String id = idTextField.getText();
            String brand = brandTextField.getText();
            String model = modelTextField.getText();
            String color = colorTextField.getText();
            int cubicCapacity = Integer.parseInt(cubicCapacityTextField.getText());
            int nrOfSeats = Integer.parseInt(nrOfSeatsTextField.getText());
            double avgFuelConsumption = Double.parseDouble(avgFuelConsumptionTextField.getText());
            double price = Double.parseDouble(priceTextField.getText());

            if (brand.isEmpty() || model.isEmpty() || color.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill in all fields!");
                alert.showAndWait();
                return;
            }

            carService.updateCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
            parentController.populateCarsList();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Car updated successfully!");
            alert.showAndWait();

            closeWindow();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter valid numbers!");
            alert.showAndWait();
        } catch (ValidationException | RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error updating car: " + e.getMessage());
            alert.showAndWait();
        }
    }

    @FXML
    void cancelButtonHandler(ActionEvent event) {
        closeWindow();
    }

    private void closeWindow() {
        Stage stage = (Stage) cancelButton.getScene().getWindow();
        stage.close();
    }
}
