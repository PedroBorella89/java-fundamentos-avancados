package functional.function.application;

import functional.function.entities.Car;
import functional.function.models.service.CarService;
import functional.function.util.UpperCaseName;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Function;
import java.util.stream.Collectors;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        List<Car> cars = new ArrayList<>();

        cars.add(new Car("Civic", 120000.00));
        cars.add(new Car("T-Cross", 110000.00));
        cars.add(new Car("Compass", 160000.00));
        cars.add(new Car("Toro", 125000.00));
        cars.add(new Car("HB20", 100000.00));

        // 1. Implementação da interface em uma classe
        // A função map pega uma coleção de valores e aplica a cada elemento a função entre parênteses
        // List<String> names = cars.stream().map(new UpperCaseName()).collect(Collectors.toList());
        // names.forEach(System.out::println);

        // 2. Referência com método estático
        // List<String> names = cars.stream()
        // .map(Car::staticUpperCase)
        // .collect(Collectors.toList());
        // names.forEach(System.out::println);

        // 3. Referência com método não estático
        // List<String> names = cars.stream().map(Car::nonStaticUpperCase).collect(Collectors.toList());
        // names.forEach(System.out::println);

        // 4. Expressão lambda declarada
        // Function<Car, String> function = car -> car.getModel().toUpperCase();
        // List<String> names = cars.stream().map(function).collect(Collectors.toList());
        // names.forEach(System.out::println);

        // 5. Expressão lamba inline
        // List<String> names = cars.stream().map(car -> car.getModel().toUpperCase()).collect(Collectors.toList());
        // names.forEach(System.out::println);

        // Soma com filtro
        CarService carService = new CarService();
        double sum = carService.filteredSum(cars, car -> car.getModel().charAt(0) == 'C');
        System.out.println("Sum = " + String.format("$%.2f", sum));
    }
}
