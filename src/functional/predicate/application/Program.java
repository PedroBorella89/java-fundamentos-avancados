package functional.predicate.application;

import functional.comparator.entities.Product;
import functional.predicate.util.ProductPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Predicate;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        List<Product> products = new ArrayList<>();

        products.add(new Product("TV", 900.00));
        products.add(new Product("Mouse", 50.00));
        products.add(new Product("Tablet", 350.50));
        products.add(new Product("HD Case", 80.90));

        // 1. Implementação da interface em uma classe
        // products.removeIf(new ProductPredicate());

        // 2. Expressão lambda declarada em uma variável
        // Predicate<Product> predicate = p -> p.getPrice() >= 100.0;
        // products.removeIf(predicate);

        // 3. Expressão lambda diretamente no argumento
        products.removeIf(p -> p.getPrice() >= 100.0);

        for (Product p : products) {
            System.out.println(p);
        }
    }
}
