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
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ReservationService {
    private IRepository<String, Reservation> repo;
    private ReservationValidator validator;
    private AbstractFilter<Reservation> filter;

    public ReservationService(IRepository<String, Reservation> repository, ReservationValidator validator) {
        this.repo = repository;
        this.validator = validator;
        this.filter = null;
    }

    public void addReservation(String id, int startDate, int endDate, String carId, String customerName) throws RepositoryException, ValidationException {
        Reservation reservation = new Reservation(id, startDate, endDate, carId, customerName);
        this.validator.validate(reservation);
        this.repo.add(id, reservation);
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
        this.repo.modify(id, reservation);
    }

    public Optional<Reservation> deleteReservation(String id) {
        return this.repo.delete(id);
    }

    public void setFilter(AbstractFilter<Reservation> filter) {
        this.filter = filter;
    }

    public void clearFilter() {
        this.filter = null;
    }
}
