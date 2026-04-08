package example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class StreamNumberGeneration {

    public void printThreeMostExpensiveProducts (final List <Order> orders) {
        Map<String, Double> productsWithTotalCost = orders.stream()
                .collect(Collectors.groupingBy(Order::getProduct,
                        Collectors.summingDouble(Order::getCost)));
        productsWithTotalCost.entrySet().stream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(3)
                .forEach(entry ->
                        System.out.printf("Продукт: %-15s Сумма: %10.2f. %n", entry.getKey(), entry.getValue()));
    }
}
