package service;

import domain.Reservation;
import filter.AbstractFilter;
import repo.IRepository;
import repo.RepositoryException;
import validator.ReservationValidator;
import validator.ValidationException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Stack;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ReservationService {
    private IRepository<String, Reservation> repo;
    private ReservationValidator validator;
    private AbstractFilter<Reservation> filter;
    private Stack<IAction<?>> undoStack;
    private Stack<IAction<?>> redoStack;

    public ReservationService(IRepository<String, Reservation> repository, ReservationValidator validator) {
        this.repo = repository;
        this.validator = validator;
        this.filter = null;
        this.undoStack = new Stack<>();
        this.redoStack = new Stack<>();
    }

    public void addReservation(String id, int startDate, int endDate, String carId, String customerName) throws RepositoryException, ValidationException {
        Reservation reservation = new Reservation(id, startDate, endDate, carId, customerName);
        this.validator.validate(reservation);
        this.repo.add(id, reservation);
        
        undoStack.push(new ActionAdd<>(repo, reservation));
        redoStack.clear();
    }

    public Iterable<Reservation> getReservations() {
        if (this.filter == null) {
            return this.repo.getAll();
        }

        return StreamSupport.stream(this.repo.getAll().spliterator(), false)
                .filter(reservation -> this.filter.accept(reservation))
                .collect(Collectors.toList());
    }

    public Optional<Reservation> getReservationById(String id) {
        return this.repo.findById(id);
    }

    public void updateReservation(String id, int startDate, int endDate, String carId, String customerName) throws ValidationException, RepositoryException {
        Reservation reservation = new Reservation(id, startDate, endDate, carId, customerName);
        this.validator.validate(reservation);
        
        Optional<Reservation> oldReservationOpt = repo.findById(id);
        if (oldReservationOpt.isPresent()) {
            Reservation oldReservation = oldReservationOpt.get();
            this.repo.modify(id, reservation);
            undoStack.push(new ActionUpdate<>(repo, reservation, oldReservation));
            redoStack.clear();
        } else {
            this.repo.modify(id, reservation);
        }
    }

    public Optional<Reservation> deleteReservation(String id) {
        Optional<Reservation> oldReservationOpt = repo.findById(id);
        
        if (oldReservationOpt.isPresent()) {
            Reservation oldReservation = oldReservationOpt.get();
            repo.delete(id);
            undoStack.push(new ActionRemove<>(repo, oldReservation));
            redoStack.clear();
            return Optional.of(oldReservation);
        }
        return Optional.empty();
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

    public void setFilter(AbstractFilter<Reservation> filter) {
        this.filter = filter;
    }

    public void clearFilter() {
        this.filter = null;
    }
}
