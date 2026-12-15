package functional.function.models.service;

import functional.function.entities.Car;

import java.util.List;
import java.util.function.Predicate;

public class CarService {

    public double filteredSum(List<Car> cars, Predicate<Car> predicate) {
        double sum = 0.0;
        for (Car car : cars) {
            if (predicate.test(car)) {
                sum += car.getPrice();
            }
        }
        return sum;
    }
}
