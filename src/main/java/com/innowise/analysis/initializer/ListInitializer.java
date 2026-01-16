package com.innowise.analysis.initializer;

import com.innowise.analysis.entity.*;

import java.time.LocalDateTime;
import java.util.List;

public class ListInitializer {

    public static List<Order> createOrders() {
         return List.of(

                new Order(
                        "ORD-1001",
                        LocalDateTime.of(2025, 1, 10, 12, 30),
                        new Customer(
                                "CUST-1",
                                "Ivan Petrov",
                                "ivan.petrov@mail.com",
                                LocalDateTime.of(2022, 5, 10, 9, 0),
                                30,
                                "Minsk"
                        ),
                        List.of(
                                new OrderItem("iPhone 15", 1, 1200.0, Category.ELECTRONICS),
                                new OrderItem("iPhone Case", 2, 25.0, Category.ELECTRONICS)
                        ),
                        OrderStatus.DELIVERED
                ),

                new Order(
                        "ORD-1002",
                        LocalDateTime.of(2025, 1, 12, 15, 0),
                        new Customer(
                                "CUST-2",
                                "Anna Ivanova",
                                "anna.ivanova@mail.com",
                                LocalDateTime.of(2023, 3, 18, 10, 0),
                                25,
                                "Berlin"
                        ),
                        List.of(
                                new OrderItem("Java Programming Book", 1, 45.0, Category.BOOKS)
                        ),
                        OrderStatus.DELIVERED
                ),

                new Order(
                        "ORD-1003",
                        LocalDateTime.of(2025, 1, 14, 18, 20),
                        new Customer(
                                "CUST-3",
                                "John Smith",
                                "john.smith@mail.com",
                                LocalDateTime.of(2021, 11, 5, 14, 0),
                                40,
                                "London"
                        ),
                        List.of(
                                new OrderItem("Perfume", 1, 80.0, Category.BEAUTY),
                                new OrderItem("Perfume", 1, 80.0, Category.BEAUTY)
                        ),
                        OrderStatus.DELIVERED
                ),

                new Order(
                        "ORD-1004",
                        LocalDateTime.of(2025, 1, 16, 11, 45),
                        new Customer(
                                "CUST-1",
                                "Ivan Petrov",
                                "ivan.petrov@mail.com",
                                LocalDateTime.of(2022, 5, 10, 9, 0),
                                30,
                                "Minsk"
                        ),
                        List.of(
                                new OrderItem("T-Shirt", 3, 30.0, Category.CLOTHING)
                        ),
                        OrderStatus.SHIPPED
                ),

                new Order(
                        "ORD-1005",
                        LocalDateTime.of(2025, 1, 18, 9, 10),
                        new Customer(
                                "CUST-1",
                                "Ivan Petrov",
                                "ivan.petrov@mail.com",
                                LocalDateTime.of(2022, 5, 10, 9, 0),
                                30,
                                "Minsk"
                        ),
                        List.of(
                                new OrderItem("LEGO Set", 2, 65.0, Category.TOYS)
                        ),
                        OrderStatus.PROCESSING
                ),

                new Order(
                        "ORD-1006",
                        LocalDateTime.of(2025, 1, 20, 13, 0),
                        new Customer(
                                "CUST-1",
                                "Ivan Petrov",
                                "ivan.petrov@mail.com",
                                LocalDateTime.of(2022, 5, 10, 9, 0),
                                30,
                                "Minsk"
                        ),
                        List.of(
                                new OrderItem("Vacuum Cleaner", 1, 300.0, Category.HOME)
                        ),
                        OrderStatus.DELIVERED
                ),

                new Order(
                        "ORD-1007",
                        LocalDateTime.of(2025, 1, 22, 16, 40),
                        new Customer(
                                "CUST-1",
                                "Ivan Petrov",
                                "ivan.petrov@mail.com",
                                LocalDateTime.of(2022, 5, 10, 9, 0),
                                30,
                                "Minsk"
                        ),
                        List.of(
                                new OrderItem("Notebook", 5, 5.0, Category.BOOKS)
                        ),
                        OrderStatus.NEW
                ),

                new Order(
                        "ORD-1008",
                        LocalDateTime.of(2025, 1, 24, 10, 15),
                        new Customer(
                                "CUST-1",
                                "Ivan Petrov",
                                "ivan.petrov@mail.com",
                                LocalDateTime.of(2022, 5, 10, 9, 0),
                                30,
                                "Minsk"
                        ),
                        List.of(
                                new OrderItem("Toy Car", 1, 20.0, Category.TOYS)
                        ),
                        OrderStatus.CANCELLED
                )
        );
    }
}