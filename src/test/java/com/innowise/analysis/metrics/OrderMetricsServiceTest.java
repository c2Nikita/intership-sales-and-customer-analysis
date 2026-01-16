package com.innowise.analysis.metrics;

import com.innowise.analysis.entity.*;
import com.innowise.analysis.initializer.ListInitializer;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderMetricsServiceTest {

    private static List<Order> orders;
    private static OrderMetricsService service;

    @BeforeAll
    static void setUp() {
        orders = ListInitializer.createOrders();
        service = new OrderMetricsService();
    }

    @Test
    void testCalculateTotalIncome() {
        double totalIncome = service.calculateTotalIncome(orders);
        assertEquals(1755.0, totalIncome, 0.01);
    }

    @Test
    void testUniqueCities() {
        List<String> cities = service.uniqueCities(orders);
        assertTrue(cities.contains("Minsk"));
        assertTrue(cities.contains("Berlin"));
        assertTrue(cities.contains("London"));
        assertEquals(3, cities.size());
    }

    @Test
    void testMostPopularProduct() {
        String popular = service.mostPopularProduct(orders);
        assertEquals("Notebook", popular);
    }

    @Test
    void testCustomerWithMoreThanFiveOrders() {
        List<Customer> customers = service.customerWithMoreThanFiveOrders(orders);
        assertEquals(1, customers.size());
        assertEquals("CUST-1", customers.get(0).getCustomerId());
    }

    @Test
    void testCalculateAverageCheckForDelivered() {
        double averageCheck = service.calculateAverageCheckForDelivered(orders);
        assertEquals(438.75, averageCheck, 0.01);
    }
}
