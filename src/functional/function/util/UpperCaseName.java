package functional.function.util;

import functional.function.entities.Car;

import java.util.function.Function;

public class UpperCaseName implements Function<Car, String> {

    @Override
    public String apply(Car car) {
        return car.getModel().toUpperCase();
    }
}
