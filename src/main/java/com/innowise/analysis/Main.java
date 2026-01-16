package com.innowise.analysis;


import com.innowise.analysis.entity.*;
import com.innowise.analysis.initializer.ListInitializer;
import com.innowise.analysis.metrics.OrderMetricsService;

import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Order> list = ListInitializer.createOrders();
        OrderMetricsService orderMetricsService = new OrderMetricsService();
    }
}