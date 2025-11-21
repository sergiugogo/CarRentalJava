package filter;

import domain.Car;

public class FilterCarBySeats implements AbstractFilter<Car> {
    private int minSeats;

    public FilterCarBySeats(int minSeats) {
        this.minSeats = minSeats;
    }

    @Override
    public boolean accept(Car car) {
        return car.getNrOfSeats() >= this.minSeats;
    }
}
