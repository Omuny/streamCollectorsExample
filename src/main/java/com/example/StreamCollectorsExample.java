package com.example;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

class Order {
    private String product;
    private double cost;

    public Order(String product, double cost) {
        this.product = product;
        this.cost = cost;
    }

    public String getProduct() {
        return product;
    }

    public double getCost() {
        return cost;
    }
}

public class StreamCollectorsExample {
    public static void main(String[] args) {
        // 1. Создание списка заказов
        List<Order> orders = List.of(
                new Order("Laptop", 1200.0),
                new Order("Smartphone", 800.0),
                new Order("Laptop", 1500.0),
                new Order("Tablet", 500.0),
                new Order("Smartphone", 900.0)
        );

        // 2 и 3. Группировка заказов по продуктам и вычисление общей стоимости для каждого
        Map<String, Double> totalCostByProduct = orders.stream()
                .collect(Collectors.groupingBy(
                        Order::getProduct,
                        Collectors.summingDouble(Order::getCost)
                ));

        // 4. Сортировка продуктов по убыванию общей стоимости
        // Получаем список пар (продукт, стоимость), отсортированный по убыванию стоимости
        // UPD. Пришлось в comparingDouble явно прописать Map.Entry<String, Double> из-за возвращаемого <T>
        List<Map.Entry<String, Double>> sortedProducts = totalCostByProduct.entrySet().stream()
                .sorted(Comparator.comparingDouble((Map.Entry<String, Double> entry) -> entry.getValue()).reversed())
                .toList();

        // 5. Выбор трех самых дорогих продуктов (или всех, если меньше трех)
        List<Map.Entry<String, Double>> topThree = sortedProducts.stream()
                .limit(3)
                .toList();

        // 6. Вывод результата: список трех самых дорогих продуктов с их общей стоимостью
        System.out.println("Три самых дорогих продукта:");
        double totalCostOfTopThree = 0.0;
        for (Map.Entry<String, Double> entry : topThree) {
            System.out.printf("- %s: %.2f%n", entry.getKey(), entry.getValue());
            totalCostOfTopThree += entry.getValue();
        }
        System.out.printf("Общая стоимость этих продуктов: %.2f%n", totalCostOfTopThree);
    }
}