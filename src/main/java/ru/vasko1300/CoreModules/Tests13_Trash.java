package ru.vasko1300.CoreModules;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.DoubleStream;
import java.util.stream.Stream;

public class Tests13_Trash {
    static void main(String[] args) {
        System.out.println(Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .reduce((a,b) -> a*b)
                .get()
        );
        System.out.println(Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .reduce(0, (a,b) -> a*b)
        );
        System.out.println(Stream.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)
                .reduce(100, (a,b) -> a*b)
        );
        List<Order> orders = new ArrayList<>();
        orders.add(new Order(1, 100.0, "PAID"));
        orders.add(new Order(2, 200.0, "NEW"));
        orders.add(new Order(3, 300.0, "PAID"));
        orders.add(new Order(4, 400.0, "SHIPPED"));
        orders.add(new Order(5, 500.0, "PAID"));

        Double paidSum = 0.0;
        for(Order order : orders) {
            if(order.status == "PAID") {paidSum += order.amount;}
        }
        System.out.println(paidSum);

        double paidSums = orders.stream()
                .filter(order -> "PAID".equals(order.status))
                .mapToDouble(order -> order.amount)
                .sum();
        System.out.println(paidSums);

        List<String> sentences = Arrays.asList(
                "Hello world",
                "Java streams are powerful",
                "flatMap is useful"
        );

        List<String> cities = Arrays.asList(
                "Санкт-Петербург",
                "Москва",
                "Новосибирск",
                "Екатеринбург",
                "Казань"
        );
        System.out.println(
                cities.stream()
                .max(String::compareTo)
                .get()
        );

        List<String> words = sentences.stream()
                .flatMap(sentence -> Arrays.stream(sentence.split(" ")))
                .collect(Collectors.toList());

        System.out.println(words);
    }
    static class Order {
        int id;
        double amount;
        String status;
        Order(int id, double amount, String status) {
            this.id = id;
            this.amount = amount;
            this.status = status;
        }
    }

}