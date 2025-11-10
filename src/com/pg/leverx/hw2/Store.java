package com.pg.leverx.hw2;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.*;
import java.util.concurrent.*;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;

public class Store {
    private static final Random RANDOM_GEN = new Random();
    private static final double MIN_PRICE = 0.01;
    private static final double MAX_PRICE = 1000.00;

    public final ConcurrentMap<Product, StockQuantity> warehouse;
    public final CopyOnWriteArrayList<Order> processedOrders;
    public final BlockingQueue<Order> queuedOrders;

    public Store(int maxProductCount, int maxQuantity) {
        this.warehouse = initializeWarehouse(maxProductCount, maxQuantity);
        this.processedOrders = new CopyOnWriteArrayList<>();
        this.queuedOrders = new LinkedBlockingQueue<>();
    }

    // product catalog: all products from the warehouse where quantity is not zero
    public List<Map.Entry<Product, Integer>> getProductCatalog() {
        return this.warehouse.entrySet().parallelStream()
                .filter(productEntry -> productEntry.getValue().available > 0)
                .map(productEntry ->
                        Map.entry(productEntry.getKey(), productEntry.getValue().available)
                )
                .toList();
    }

    public boolean placeReservation(Reservation reservation) {
        AtomicBoolean success = new AtomicBoolean(false);
        this.warehouse.computeIfPresent(reservation.product, (_, qtyInStock) -> {
            if (qtyInStock.available < reservation.quantity) {
                // if a customer reserved more than currently available (because another order/reservation
                // for the same product already went through and some items were sold/reserved),
                // we won't proceed with the reservation
                return qtyInStock;
            }

            success.set(true);
            return new StockQuantity(
                    qtyInStock.available - reservation.quantity,
                    qtyInStock.reserved + reservation.quantity
            );
        });

        return success.get();
    }

    public void cancelReservation(Reservation reservation) {
        this.warehouse.computeIfPresent(reservation.product, (_, qtyInStock) -> new StockQuantity(
                qtyInStock.available + reservation.quantity,
                qtyInStock.reserved - reservation.quantity
        ));
    }

    public Analytics getStoreAnalytics(int bestsellersCount) {
        int processedCount = Math.toIntExact(this.processedOrders.parallelStream()
                .filter(o -> o.getStatus() != Order.OrderStatus.NOT_PROCESSED)
                .count());
        int fulfilledCount = Math.toIntExact(this.processedOrders.parallelStream()
                .filter(o -> o.getStatus() == Order.OrderStatus.PROCESSED_FULFILLED)
                .count());
        BigDecimal totalProfit = this.processedOrders.parallelStream()
                .filter(o -> o.getStatus() == Order.OrderStatus.PROCESSED_FULFILLED)
                .map(o -> o.product.price.multiply(BigDecimal.valueOf(o.quantity)))
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        List<Map.Entry<Product, Integer>> bestsellers = this.processedOrders.parallelStream()
                .filter(o -> o.getStatus() == Order.OrderStatus.PROCESSED_FULFILLED)
                .map(o -> new AbstractMap.SimpleEntry<>(o.product, o.quantity))
                .collect(Collectors.groupingByConcurrent(Map.Entry::getKey, Collectors.summingInt(Map.Entry::getValue))).entrySet().parallelStream()
                .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))
                .limit(bestsellersCount)
                .toList();

        return new Analytics(processedCount, fulfilledCount, totalProfit, bestsellers);
    }

    // method for debug purposes
    public void printWarehouseInfo() {
        System.out.println("Current warehouse status:");
        List<Map.Entry<Product, StockQuantity>> entries = this.warehouse.entrySet().parallelStream()
                .sorted(Comparator.comparingInt(e -> e.getKey().productId))
                .toList();
        for (Map.Entry<Product, StockQuantity> entry : entries) {
            System.out.println(entry.getKey() + " (" + entry.getValue() + ")");
        }
    }

    // method for debug purposes
    public void printSoldProductsInfo() {
        System.out.println("Sold products info:");
        List<Map.Entry<Product, Integer>> soldProducts = this.processedOrders.parallelStream()
                .filter(o -> o.getStatus() == Order.OrderStatus.PROCESSED_FULFILLED)
                .map(o -> new AbstractMap.SimpleEntry<>(o.product, o.quantity))
                .collect(Collectors.groupingByConcurrent(Map.Entry::getKey, Collectors.summingInt(Map.Entry::getValue))).entrySet().parallelStream()
                .sorted(Comparator.comparingInt(e -> e.getKey().productId))
                .toList();
        for (Map.Entry<Product, Integer> soldProduct : soldProducts) {
            BigDecimal productProfit = soldProduct.getKey().price.multiply(BigDecimal.valueOf(soldProduct.getValue()));
            System.out.println(soldProduct.getKey() + " (x" + soldProduct.getValue() + ", " + productProfit + ")");
        }
    }

    private static ConcurrentMap<Product, StockQuantity> initializeWarehouse(int maxProductCount, int maxQuantity) {
        ConcurrentMap<Product, StockQuantity> warehouse = new ConcurrentHashMap<>();
        int productIdCount = RANDOM_GEN.nextInt(1, maxProductCount + 1);
        System.out.println("There are " + productIdCount + " products in the warehouse:");
        for (int i = 0; i < productIdCount; i++) {
            BigDecimal price = BigDecimal.valueOf(RANDOM_GEN.nextDouble(MIN_PRICE, MAX_PRICE)).setScale(2, RoundingMode.HALF_UP);
            Product product = new Product(i + 1, price);
            int quantity = RANDOM_GEN.nextInt(1, maxQuantity + 1);
            // this code is run once at program startup in a single thread, so we can use 'put' safely
            warehouse.put(product, new StockQuantity(quantity, 0));
            System.out.println(product + " (" + quantity + ")");
        }
        return warehouse;
    }

    public static class Analytics {
        // since the requirements don't specify whether an order has to be fulfilled successfully
        // in order to be counted in the total number of orders, I've decided to keep track of
        // all processed orders as well as of the successful orders
        public int processedOrderCount;
        public int fulfilledOrderCount;
        public BigDecimal totalProfit;
        public List<Map.Entry<Product, Integer>> bestsellers;

        public Analytics(
                int processedOrderCount, int fulfilledOrderCount,
                BigDecimal totalProfit, List<Map.Entry<Product, Integer>> bestsellers
        ) {
            this.processedOrderCount = processedOrderCount;
            this.fulfilledOrderCount = fulfilledOrderCount;
            this.totalProfit = totalProfit;
            this.bestsellers = bestsellers;
        }

        public String getPrettyPrintString() {
            StringBuilder message = new StringBuilder("Store analytics:")
                    .append("\n- orders processed: ").append(this.processedOrderCount)
                    .append("\n- orders fulfilled successfully: ").append(this.fulfilledOrderCount)
                    .append("\n- total profits: ").append(this.totalProfit)
                    .append("\n- top ").append(this.bestsellers.size()).append(" bestsellers: ");
            for (int i = 0; i < this.bestsellers.size(); i++) {
                Map.Entry<Product, Integer> bestseller = this.bestsellers.get(i);
                message.append("\n  ").append(i + 1)
                        .append(") Product ").append(bestseller.getKey().productId)
                        .append(", ").append(bestseller.getValue()).append(" items sold");
            }

            return message.toString();
        }

        @Override
        public String toString() {
            return "Analytics{" +
                    "processedOrderCount=" + processedOrderCount +
                    ", fulfilledOrderCount=" + fulfilledOrderCount +
                    ", totalProfit=" + totalProfit +
                    ", bestsellers=" + bestsellers +
                    '}';
        }
    }
}
