package gui_fxml;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import repo.RepositoryException;
import service.ReservationService;
import validator.ValidationException;

public class AddReservationController {
    private ReservationService reservationService;
    private Controller parentController;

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
    private Button cancelButton;

    public AddReservationController(ReservationService reservationService, Controller parentController) {
        this.reservationService = reservationService;
        this.parentController = parentController;
    }

    @FXML
    void saveButtonHandler(ActionEvent event) {
        try {
            String id = idTextField.getText();
            int startDate = Integer.parseInt(startDateTextField.getText());
            int endDate = Integer.parseInt(endDateTextField.getText());
            String carId = carIdTextField.getText();
            String customerName = customerNameTextField.getText();

            if (id.isEmpty() || carId.isEmpty() || customerName.isEmpty()) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please fill in all fields!");
                alert.showAndWait();
                return;
            }

            reservationService.addReservation(id, startDate, endDate, carId, customerName);
            parentController.populateReservationsList();

            Alert alert = new Alert(Alert.AlertType.INFORMATION, "Reservation added successfully!");
            alert.showAndWait();

            closeWindow();
        } catch (NumberFormatException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter valid dates (YYYYMMDD)!");
            alert.showAndWait();
        } catch (ValidationException | RepositoryException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Error adding reservation: " + e.getMessage());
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
