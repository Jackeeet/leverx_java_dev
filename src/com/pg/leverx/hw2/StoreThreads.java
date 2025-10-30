package com.pg.leverx.hw2;

import java.util.concurrent.*;

class StoreThreads {
    public static void main(String[] args) throws InterruptedException {
        if (args.length < 2) {
            System.err.println("Usage: java Main <number of customers> <number of workers> [max number of products] [max quantity] [debug]");
            System.exit(1);
        }

        try {
            int customerCount = Integer.parseInt(args[0]);
            int workerCount = Integer.parseInt(args[1]);

            if (customerCount <= 0 || workerCount <= 0) {
                System.err.println("Error: number of customers and number of workers must be positive integers.");
                System.exit(1);
            }

            int maxProducts = args.length > 2 ? parseIntOrDefault(args[2], 10) : 10;
            int maxQuantity = args.length > 3 ? parseIntOrDefault(args[3], 20) : 20;

            if (maxProducts <= 0 || maxQuantity <= 0) {
                System.err.println("Error: max number of products and max quantity must be positive integers.");
                System.exit(1);
            }

            boolean debug = false;
            if (args.length > 4) {
                debug = Boolean.parseBoolean(args[4]);
            }

            // instantiating Store creates and fills the 'warehouse' ConcurrentHashMap
            Store store = new Store(maxProducts, maxQuantity);

            ExecutorService executor = Executors.newCachedThreadPool();
            for (int i = 0; i < customerCount; i++) {
                executor.submit(new Customer(i + 1, store));
            }
            for (int i = 0; i < workerCount; i++) {
                executor.submit(new OrderWorker(i + 1, store));
            }

            executor.shutdown();
            boolean _ = executor.awaitTermination(15, TimeUnit.SECONDS);

            if (debug) {
                System.out.println("----");
                store.printWarehouseInfo();
                System.out.println("----");
                store.printSoldProductsInfo();
                System.out.println("----");
            }

            System.out.println(store.getStoreAnalytics(3).getPrettyPrintString());
        } catch (NumberFormatException e) {
            System.err.println("Error: number of customers and number of workers must be positive integers.");
        }
    }

    private static int parseIntOrDefault(String s, int defaultValue) {
        try {
            return Integer.parseInt(s);
        } catch (NumberFormatException e) {
            System.err.println("Invalid integer value " + s + ", using default value " + defaultValue);
            return defaultValue;
        }
    }
}