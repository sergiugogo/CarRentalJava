package service;

import domain.Car;
import domain.Reservation;
import filter.AbstractFilter;
import repo.IRepository;
import repo.RepositoryException;
import validator.CarValidator;
import validator.ValidationException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class CarServices {
    private IRepository<String, Car> repo;
    private IRepository<String, Reservation> reservationRepo;
    private CarValidator validator;
    private AbstractFilter<Car> filter;
    private Stack<IAction<?>> undoStack;
    private Stack<IAction<?>> redoStack;

    public CarServices(IRepository<String, Car> repo, CarValidator validator) {
        this.repo = repo;
        this.validator = validator;
        this.filter = null;
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public CarServices(IRepository<String, Car> repo, IRepository<String, Reservation> reservationRepo, CarValidator validator) {
        this.repo = repo;
        this.reservationRepo = reservationRepo;
        this.validator = validator;
        this.filter = null;
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public void setReservationRepository(IRepository<String, Reservation> reservationRepo) {
        this.reservationRepo = reservationRepo;
    }

    public void addCar(String id, String brand, String model, String color, int cubicCapacity, int nrOfSeats, double avgFuelConsumption, double price) throws ValidationException, RepositoryException {
        Car car = new Car(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
        this.validator.validate(car);
        this.repo.add(id, car);
        
        undoStack.push(new ActionAdd<>(repo, car));
        redoStack.clear();
    }

    public Iterable<Car> getCars() {
        if (this.filter == null) {
            return this.repo.getAll();
        }

        return StreamSupport.stream(this.repo.getAll().spliterator(), false)
                .filter(car -> this.filter.accept(car))
                .collect(Collectors.toList());
    }

    public Optional<Car> getCarById(String id) {
        return this.repo.findById(id);
    }

    public void updateCar(String id, String brand, String model, String color, int cubicCapacity, int nrOfSeats, double avgFuelConsumption, double price) throws ValidationException, RepositoryException {
        Car car = new Car(id, brand, model, color, cubicCapacity, nrOfSeats, avgFuelConsumption, price);
        this.validator.validate(car);
        
        Optional<Car> oldCarOpt = repo.findById(id);
        if (oldCarOpt.isPresent()) {
            Car oldCar = oldCarOpt.get();
            this.repo.modify(id, car);
            undoStack.push(new ActionUpdate<>(repo, car, oldCar));
            redoStack.clear();
        } else {
            this.repo.modify(id, car);
        }
    }

    public Optional<Car> deleteCar(String id) {

        Optional<Car> oldCarOpt = repo.findById(id);

        if (!oldCarOpt.isPresent()) {return Optional.empty();}

        Car oldCar = oldCarOpt.get();
        MultipleAction multipleAction = new MultipleAction();
        if (reservationRepo != null) {
            List<Reservation> reservationsToDelete = StreamSupport.stream(
                    reservationRepo.getAll().spliterator(), false)
                    .filter(r -> r.getCarId().equals(id))
                    .collect(Collectors.toList());
            
            for (Reservation reservation : reservationsToDelete) {
                reservationRepo.delete(reservation.getID());
                multipleAction.addAction(new ActionRemove<>(reservationRepo, reservation));
            }
        }

        repo.delete(id);

        List<IAction<?>> actions = new ArrayList<>();
        actions.add(new ActionRemove<>(repo, oldCar));
        actions.add(multipleAction);
        undoStack.push(new MultipleAction(actions));
        redoStack.clear();
        
        return Optional.of(oldCar);
    }
    
    public void undo() throws RepositoryException {
        if (!undoStack.isEmpty()) {
            IAction<?> action = undoStack.pop();
            action.executeUndo();
            redoStack.push(action);
        }
    }
    
    public void redo() throws RepositoryException {
        if (!redoStack.isEmpty()) {
            IAction<?> action = redoStack.pop();
            action.executeRedo();
            undoStack.push(action);
        }
    }
    
    public boolean canUndo() {
        return !undoStack.isEmpty();
    }
    
    public boolean canRedo() {
        return !redoStack.isEmpty();
    }

    public void setFilter(AbstractFilter<Car> filter) {
        this.filter = filter;
    }

    public void clearFilter() {
        this.filter = null;
    }
}
