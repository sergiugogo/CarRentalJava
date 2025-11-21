package repo;

import domain.Car;
import java.util.ArrayList;
import java.util.List;

public class CarRepository extends MemoryRepository<String, Car> {

    public List<Car> findByBrand(String brand) {
        List<Car> result = new ArrayList<>();
        for(Car car : this.getAll()) {
            if(car.getBrand().equalsIgnoreCase(brand)) {
                result.add(car);
            }
        }
        return result;
    }

    public List<Car> findByColor(String color) {
        List<Car> result = new ArrayList<>();
        for(Car car : this.getAll()) {
            if(car.getColor().equalsIgnoreCase(color))
                result.add(car);
        }
        return result;
    }

    public Car findCheapest() {
        Car cheapest = null;
        for(Car car : this.getAll()) {
            if(cheapest == null || car.getPrice() < cheapest.getPrice()) {
                cheapest = car;
            }
        }
        return cheapest;
    }
}
