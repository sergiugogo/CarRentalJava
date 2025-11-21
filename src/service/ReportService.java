package service;

import domain.Car;
import domain.Reservation;
import repo.IRepository;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ReportService {
    private IRepository<String, Car> carRepo;
    private IRepository<String, Reservation> reservationRepo;

    public ReportService(IRepository<String, Car> carRepo, IRepository<String, Reservation> reservationRepo) {
        this.carRepo = carRepo;
        this.reservationRepo = reservationRepo;
    }

    public List<Car> getCarsRentedByCustomer(String customerName) {
        List<String> carIds = StreamSupport.stream(reservationRepo.getAll().spliterator(), false)
                .filter(reservation -> reservation.getCustomerName().equalsIgnoreCase(customerName))
                .map(Reservation::getCarId)
                .distinct()
                .collect(Collectors.toList());

        return StreamSupport.stream(carRepo.getAll().spliterator(), false)
                .filter(car -> carIds.contains(car.getID()))
                .collect(Collectors.toList());
    }

    public List<String> getCustomersWhoRentedCar(String carId) {
        return StreamSupport.stream(reservationRepo.getAll().spliterator(), false)
                .filter(reservation -> reservation.getCarId().equals(carId))
                .map(Reservation::getCustomerName)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }


    public List<Reservation> getReservationsByCustomerAndDateRange(String customerName, int startDate, int endDate) {
        return StreamSupport.stream(reservationRepo.getAll().spliterator(), false)
                .filter(reservation -> reservation.getCustomerName().equalsIgnoreCase(customerName))
                .filter(reservation -> reservation.getStartDate() >= startDate && reservation.getEndDate() <= endDate)
                .sorted((r1, r2) -> Integer.compare(r1.getStartDate(), r2.getStartDate()))
                .collect(Collectors.toList());
    }

    public Map<String, List<Car>> getCarsByPriceRangeGroupedByBrand(double minPrice, double maxPrice) {
        return StreamSupport.stream(carRepo.getAll().spliterator(), false)
                .filter(car -> car.getPrice() >= minPrice && car.getPrice() <= maxPrice)
                .collect(Collectors.groupingBy(Car::getBrand));
    }

    public Map.Entry<String, Long> getMostPopularCar() {
        return StreamSupport.stream(reservationRepo.getAll().spliterator(), false)
                .collect(Collectors.groupingBy(Reservation::getCarId, Collectors.counting()))
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);
    }


    public Map<Integer, Double> getAveragePriceBySeats() {
        return StreamSupport.stream(carRepo.getAll().spliterator(), false)
                .collect(Collectors.groupingBy(
                        Car::getNrOfSeats,
                        Collectors.averagingDouble(Car::getPrice)
                ));
    }

    public List<Car> getEconomicalCarsSortedByPrice(double maxFuelConsumption) {
        return StreamSupport.stream(carRepo.getAll().spliterator(), false)
                .filter(car -> car.getAvgFuelConsumption() <= maxFuelConsumption)
                .sorted((c1, c2) -> Double.compare(c1.getPrice(), c2.getPrice()))
                .collect(Collectors.toList());
    }
}
