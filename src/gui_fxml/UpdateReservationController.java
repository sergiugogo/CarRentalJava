package gui_fxml;

import domain.Reservation;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import repo.RepositoryException;
import service.ReservationService;
import validator.ValidationException;

public class UpdateReservationController {
    private ReservationService reservationService;
    private Controller parentController;
    private Reservation reservation;

    @FXML
    private TextField idTextField;
    @FXML
    private TextField startDateTextField;
    @FXML
    private TextField endDateTextField;
    @FXML
    private TextField carIdTextField;
    @FXML
    private TextField customerNameTextField;
    @FXML
    private Button saveButton;
    @FXML
    private Button cancelButton;

    public UpdateReservationController(ReservationService reservationService, Controller parentController, Reservation reservation) {
        this.reservationService = reservationService;
        this.parentController = parentController;
        this.reservation = reservation;
    }

    @FXML
    void initialize() {
        idTextField.setText(reservation.getID());
        startDateTextField.setText(String.valueOf(reservation.getStartDate()));
        endDateTextField.setText(String.valueOf(reservation.getEndDate()));
        carIdTextField.setText(reservation.getCarId());
        customerNameTextField.setText(reservation.getCustomerName());
    }

    @FXML
    void saveButtonHandler(ActionEvent event) {
        try {
            String id = idTextField.getText();
            int startDate = Integer.parseInt(startDateTextField.getText());
            int endDate = Integer.parseInt(endDateTextField.getText());
            String carId = carIdTextField.getText();
            String customerName = customerNameTextField.getText();

            if (carId.isEmpty() || customerName.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill in all fields!");
                alert.showAndWait();
                return;
            }

            reservationService.updateReservation(id, startDate, endDate, carId, customerName);
            parentController.populateReservationsList();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Reservation updated!");
            alert.showAndWait();

            closeWindow();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter valid dates (YYYYMMDD)!");
            alert.showAndWait();
        } catch (ValidationException | RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error updating reservation: " + e.getMessage());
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
