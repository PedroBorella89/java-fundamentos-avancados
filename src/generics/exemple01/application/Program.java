package generics.exemple01.application;

import generics.exemple01.entities.Product;
import generics.exemple01.services.CalculationService;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class Program {

    public static void main(String[] args) {

        Locale.setDefault(Locale.US);

        List<Product> products = new ArrayList<>();

        String path = "C:\\Users\\Luis Fernando\\Documents\\Pedro\\MeusProjetos\\Java" +
                "\\java-fundamentos-avancados\\files\\products.txt";

        try (BufferedReader br = new BufferedReader(new FileReader(path))) {

            String line = br.readLine();
            while (line != null) {
                String[] fields = line.split(",");
                products.add(new Product(fields[0], Double.parseDouble(fields[1])));
                line = br.readLine();
            }

            Product x = CalculationService.max(products);
            System.out.println("===== Most Expensive =====");
            System.out.println(x);

        }
        catch (IOException e) {
            System.out.println("File read error: " + e.getMessage());
        }

    }
}
