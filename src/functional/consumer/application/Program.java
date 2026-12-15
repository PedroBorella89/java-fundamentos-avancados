package functional.consumer.application;

import functional.comparator.entities.Product;
import functional.consumer.util.PriceUpdate;
import functional.predicate.util.ProductPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.function.Consumer;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        List<Product> products = new ArrayList<>();

        products.add(new Product("TV", 900.00));
        products.add(new Product("Mouse", 50.00));
        products.add(new Product("Tablet", 350.50));
        products.add(new Product("HD Case", 80.90));

        // 1. Implementação da interface em uma classe
        // products.forEach(new PriceUpdate());
        // products.forEach(System.out::println);

        // 2. Referência com método estático
        // products.forEach(Product::staticPriceUpdate);
        // products.forEach(System.out::println);

        // 3. Referência com método não estático
        // products.forEach(Product::nonStaticPriceUpdate);
        // products.forEach(System.out::println);

        // 4. Expressão lambda declarada
        /* Consumer<Product> consumer = p -> p.setPrice(p.getPrice() * 1.1);
        products.forEach(consumer);
        products.forEach(System.out::println); */

        // 5. Expressão lamba inline
        products.forEach(p -> p.setPrice(p.getPrice() * 1.1));
        products.forEach(System.out::println);

    }
}
