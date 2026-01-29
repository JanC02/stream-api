package pl.chrobak.zadanie2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class Zadanie2 {
    public static void main(String args[]) {
        List<Product> products = Arrays.asList(
            new Product("Laptop Dell", "Elektronika", 3500.00),
            new Product("Mysz Logitech", "Elektronika", 150.00),
            new Product("Monitor Samsung", "Elektronika", 1200.00),
            new Product("Klawiatura Razer", "Elektronika", 450.00),
            new Product("Smartfon iPhone", "Elektronika", 4500.00),
            new Product("Krzesło biurowe", "Meble", 800.00),
            new Product("Słuchawki Sony", "Elektronika", 350.00),
            new Product("Tablet Samsung", "Elektronika", 2200.00),
            new Product("Biurko", "Meble", 1500.00),
            new Product("Drukarka HP", "Elektronika", 900.00)
        );

        System.out.println(getElectronicsProductsOver1000(products));
    }

    public static List<String> getElectronicsProductsOver1000(List<Product> products) {
        return products.stream()
                .filter(product -> product.getCategory().equals("Elektronika") && product.getPrice() > 1000.0)
                .sorted(Comparator.comparing(Product::getPrice).reversed())
                .map(Product::getName)
                .collect(Collectors.toList());

    }
}
