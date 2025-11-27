package gui;

import domain.Car;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import repo.IRepository;
import repo.RepositoryException;
import repo.CarsRepositoryDB;
import service.CarServices;
import validator.CarValidator;
import validator.ValidationException;

import java.util.Optional;

public class GUI extends Application {
    private CarServices carService;
    private ListView<Car> carsListView;
    private ObservableList<Car> carsObservableList;
    private TextField idTextField;
    private TextField brandTextField;
    private TextField modelTextField;
    private TextField colorTextField;
    private TextField cubicCapacityTextField;
    private TextField nrOfSeatsTextField;
    private TextField avgFuelConsumptionTextField;
    private TextField priceTextField;
    private Button addButton, updateButton, removeButton;

    @Override
    public void init() {
        IRepository<String, Car> carRepository = new CarsRepositoryDB("jdbc:sqlite:src/identifier.sqlite");
        CarValidator carValidator = new CarValidator();
        this.carService = new CarServices(carRepository, carValidator);
    }

    @Override
    public void start(Stage stage) throws Exception {
        VBox mainLayout = new VBox();
        
        carsListView = new ListView<>();
        carsObservableList = FXCollections.observableArrayList();
        carsListView.setItems(carsObservableList);
        
        mainLayout.getChildren().add(carsListView);

        GridPane formLayout = new GridPane();
        
        Label idLabel = new Label("ID");
        Label brandLabel = new Label("Brand");
        Label modelLabel = new Label("Model");
        Label colorLabel = new Label("Color");
        Label cubicCapacityLabel = new Label("Cubic Capacity");
        Label nrOfSeatsLabel = new Label("Nr of Seats");
        Label avgFuelConsumptionLabel = new Label("Avg Fuel Consumption");
        Label priceLabel = new Label("Price");
        
        idTextField = new TextField();
        brandTextField = new TextField();
        modelTextField = new TextField();
        colorTextField = new TextField();
        cubicCapacityTextField = new TextField();
        nrOfSeatsTextField = new TextField();
        avgFuelConsumptionTextField = new TextField();
        priceTextField = new TextField();

        formLayout.add(idLabel, 0, 0);
        formLayout.add(idTextField, 1, 0);
        formLayout.add(brandLabel, 0, 1);
        formLayout.add(brandTextField, 1, 1);
        formLayout.add(modelLabel, 0, 2);
        formLayout.add(modelTextField, 1, 2);
        formLayout.add(colorLabel, 0, 3);
        formLayout.add(colorTextField, 1, 3);
        formLayout.add(cubicCapacityLabel, 0, 4);
        formLayout.add(cubicCapacityTextField, 1, 4);
        formLayout.add(nrOfSeatsLabel, 0, 5);
        formLayout.add(nrOfSeatsTextField, 1, 5);
        formLayout.add(avgFuelConsumptionLabel, 0, 6);
        formLayout.add(avgFuelConsumptionTextField, 1, 6);
        formLayout.add(priceLabel, 0, 7);
        formLayout.add(priceTextField, 1, 7);

        this.addButton = new Button("Add");
        this.updateButton = new Button("Update");
        this.removeButton = new Button("Remove");
        
        formLayout.add(addButton, 0, 8);
        formLayout.add(updateButton, 1, 8);
        formLayout.add(removeButton, 0, 9);

        mainLayout.getChildren().add(formLayout);

        allHandlers();
        populateList();

        Scene scene = new Scene(mainLayout, 500, 500);
        stage.setScene(scene);
        stage.setTitle("Cars");
        stage.show();
    }

    private void allHandlers() {
        addButtonHandler();
        updateButtonHandler();
        removeButtonHandler();
        listViewHandler();
    }

    private void addButtonHandler() {
        this.addButton.setOnMouseClicked(e -> {
            try {
                String id = idTextField.getText();
                String brand = brandTextField.getText();
                String model = modelTextField.getText();
                String color = colorTextField.getText();
                int cubicCapacity = Integer.parseInt(cubicCapacityTextField.getText());
                int nrOfSeats = Integer.parseInt(nrOfSeatsTextField.getText());
                double avgFuelConsumption = Double.parseDouble(avgFuelConsumptionTextField.getText());
                double price = Double.parseDouble(priceTextField.getText());

                carService.addCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
                populateList();
            } catch (ValidationException | RepositoryException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
                alert.showAndWait();
            }
        });
    }

    private void updateButtonHandler() {
        this.updateButton.setOnMouseClicked(e -> {
            try {
                String id = idTextField.getText();
                String brand = brandTextField.getText();
                String model = modelTextField.getText();
                String color = colorTextField.getText();
                int cubicCapacity = Integer.parseInt(cubicCapacityTextField.getText());
                int nrOfSeats = Integer.parseInt(nrOfSeatsTextField.getText());
                double avgFuelConsumption = Double.parseDouble(avgFuelConsumptionTextField.getText());
                double price = Double.parseDouble(priceTextField.getText());

                carService.updateCar(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
                populateList();
            } catch (ValidationException | RepositoryException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, ex.getMessage());
                alert.showAndWait();
            }
        });
    }

    private void removeButtonHandler() {
        this.removeButton.setOnMouseClicked(e -> {
            String id = idTextField.getText();
            carService.deleteCar(id);
            populateList();
        });
    }

    private void listViewHandler() {
        carsListView.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
            if (newValue != null) {
                idTextField.setText(newValue.getID());
                brandTextField.setText(newValue.getBrand());
                modelTextField.setText(newValue.getModel());
                colorTextField.setText(newValue.getColor());
                cubicCapacityTextField.setText(String.valueOf(newValue.getCubicCapacity()));
                nrOfSeatsTextField.setText(String.valueOf(newValue.getNrOfSeats()));
                avgFuelConsumptionTextField.setText(String.valueOf(newValue.getAvgFuelConsumption()));
                priceTextField.setText(String.valueOf(newValue.getPrice()));
            }
        });
    }

    private void populateList() {
        carsObservableList.clear();
        for (Car car : carService.getCars()) {
            carsObservableList.add(car);
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
