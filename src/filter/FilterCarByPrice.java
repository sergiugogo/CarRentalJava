package filter;

import domain.Car;

public class FilterCarByPrice implements AbstractFilter<Car> {
    private double maxPrice;

    public FilterCarByPrice(double maxPrice) {
        this.maxPrice = maxPrice;
    }

    @Override
    public boolean accept(Car car) {
        return car.getPrice() <= this.maxPrice;
    }
}
