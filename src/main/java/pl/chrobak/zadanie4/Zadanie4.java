package pl.chrobak.zadanie4;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class Zadanie4 {
    public static void main(String[] args) {
        List<Order> orders = Arrays.asList(
            new Order("ORD001", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                    new OrderItem("Mysz Logitech", "Elektronika", 2, 150),
                    new OrderItem("Biurko Ikea", "Meble", 1, 800)
            )),
            new Order("ORD002", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                    new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                    new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
            )),
            new Order("ORD003", "W TRAKCIE", Arrays.asList(
                    new OrderItem("Smartfon iPhone", "Elektronika", 1, 4500)
            )),
            new Order("ORD004", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Monitor Samsung", "Elektronika", 2, 1200),
                    new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                    new OrderItem("Lampa LED", "Oświetlenie", 3, 120)
            )),
            new Order("ORD005", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Laptop Dell", "Elektronika", 1, 3500),
                    new OrderItem("Biurko Ikea", "Meble", 1, 800),
                    new OrderItem("Lampa LED", "Oświetlenie", 2, 120)
            )),
            new Order("ORD006", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Mysz Logitech", "Elektronika", 1, 150),
                    new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                    new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500)
            )),
            new Order("ORD007", "ANULOWANE", Arrays.asList(
                    new OrderItem("Tablet Samsung", "Elektronika", 1, 2200)
            )),
            new Order("ORD008", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Monitor Samsung", "Elektronika", 1, 1200),
                    new OrderItem("Lampa LED", "Oświetlenie", 1, 120),
                    new OrderItem("Dywan", "Dekoracje", 1, 350)
            )),
            new Order("ORD009", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Mysz Logitech", "Elektronika", 3, 150),
                    new OrderItem("Biurko Ikea", "Meble", 1, 800)
            )),
            new Order("ORD010", "ZREALIZOWANE", Arrays.asList(
                    new OrderItem("Klawiatura Razer", "Elektronika", 1, 450),
                    new OrderItem("Krzesło Herman Miller", "Meble", 1, 2500),
                    new OrderItem("Dywan", "Dekoracje", 1, 350)
            ))
        );

        System.out.println(getTopProductsByCategory(orders));
    }

    public static Map<String, List<ProductStats>> getTopProductsByCategory(List<Order> orders) {
        List<OrderItem> items = orders.stream()
                .filter(o -> o.getStatus().equals("ZREALIZOWANE"))
                .flatMap(o -> o.getItems().stream())
                .toList();

        Map<String, List<OrderItem>> byCategory = items.stream()
                .collect(Collectors.groupingBy(OrderItem::getCategory));

        return byCategory.entrySet().stream()
                .collect(Collectors.toMap(
                        e -> e.getKey(),
                        e -> e.getValue().stream()
                                .collect(Collectors.groupingBy(OrderItem::getProductName, Collectors.counting()))
                                .entrySet().stream()
                                .sorted((a, b) -> Long.compare(b.getValue(), a.getValue()))
                                .limit(3)
                                .map(p -> new ProductStats(p.getKey(), p.getValue()))
                                .collect(Collectors.toList())
                ));
    }
}
