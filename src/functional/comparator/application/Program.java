package functional.comparator.application;

import functional.comparator.entities.Product;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        List<Product> products = new ArrayList<>();

        products.add(new Product("TV", 900.00));
        products.add(new Product("Notebook", 1200.00));
        products.add(new Product("Tablet", 450.00));

        // Expressão lambda: Função anônima (não tem nome) de primeira classe (pode ser passada como argumento)
        products.sort((p1, p2) ->
                p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase()));

        //sortByPrice(products);

        for (Product p : products) {
            System.out.println(p);
        }
    }

    public static void sortByName(List<Product> products) {
        products.sort((p1, p2) -> p1.getName().toUpperCase().compareTo(p2.getName().toUpperCase()));
    }

    public static void sortByPrice(List<Product> products) {
        products.sort((p1, p2) -> p1.getPrice().compareTo(p2.getPrice()));
    }
}
