# LeverX Java Development Course Homework

## Homework 2 - Using collections, multithreading, and streams

### Program Description

The program simulates a store by creating several customers who place orders on products from the store's catalog.

The catalog is created on-demand based on the contents of the warehouse, which is represented 
by a `ConcurrentHashMap<Product, Integer>`. 

The program is based on the producer-consumer pattern, where producers (`Customer`s) put their orders into 
a `BlockingQueue<Order>`, and consumers (`OrderWorker`s) take them from the queue and try fulfilling them.

When processing an order, the `OrderWorker` uses the `ConcurrentHashMap.computeIfPresent()` method to safely 
update the remaining product quantity in the warehouse. 

If there's enough of the ordered product in stock, the order will be marked as `PROCESSED_FULFILLED`, and the required
quantity of the product will be removed from the warehouse.
If an order can't be fulfilled because another customer's order for the same product has already gone through, 
and the warehouse no longer has the required amount of items in stock, the order will be marked 
as `PROCESSED_NOT_FULFILLED`, and no extra items will be removed from the warehouse. 

### Compiling the Program

The program uses the [Apache Commons Lang 3.19.0](https://commons.apache.org/proper/commons-lang/download_lang.cgi) 
library. To compile the program, create a `lib` directory and place the library JAR there, then run the following command:

``` 
javac -d <path_to_output_directory> -cp "lib\commons-lang3-3.19.0.jar" src\com\pg\leverx\hw2\*.java
```

### Running the Program

To run the compiled program, execute the following command:

```
java -cp "<class files folder>;lib\commons-lang3-3.19.0.jar" com.pg.leverx.hw2.StoreThreads <number of customers> <number of workers> [max number of products] [max quantity] [debug (true|false)]
```

The program will immediately fill the warehouse with a random number of items in the range 
`[1, max number of products (default 10)]`, and then output their IDs, price, and random quantity 
in the range `[1, max quantity (default 20)]`. 

For example, if the program is run with the parameters `5` (customers), `3` (workers), `7` (max products), `10` (max quantity), 
the output may be as following:
```
There are 6 products in the warehouse:
[Product] ID: 1, price = 339.79 (x6)
[Product] ID: 2, price = 132.98 (x4)
[Product] ID: 3, price = 560.80 (x8)
[Product] ID: 4, price = 827.85 (x3)
[Product] ID: 5, price = 335.84 (x10)
[Product] ID: 6, price = 999.09 (x1)
```
Then, consumers will automatically start placing orders, while the workers will start processing them. 
The output will be similar to the following:
``` 
Customer 3 placed an order for product 6 x1
[Worker 1] Order 8436561818 from customer 5 fulfilled
[Worker 1] Order 0894377765 from customer 4 fulfilled
[Worker 2] Order 0817263454 from customer 3 not fulfilled
Customer 1 placed an order for product 6 x1
Customer 4 placed an order for product 6 x1
Customer 5 placed an order for product 3 x5
[Worker 3] Order 3982986910 from customer 2 fulfilled
[Worker 1] Order 8604501132 from customer 1 not fulfilled
Customer 2 placed an order for product 2 x1
```
After all the orders are processed, the program will compute the store analytics.

If the `debug` option was specified, the program will output the state of the warehouse after processing the orders, 
and a list of sold products similar to the following:
``` 
----
Current warehouse status:
[Product] ID: 1, price = 339.79 (x6)
[Product] ID: 2, price = 132.98 (x3)
[Product] ID: 3, price = 560.80 (x3)
[Product] ID: 4, price = 827.85 (x3)
[Product] ID: 5, price = 335.84 (x10)
[Product] ID: 6, price = 999.09 (x0)
----
Sold products info:
[Product] ID: 2, price = 132.98 (x1, 132.98)
[Product] ID: 3, price = 560.80 (x5, 2804.00)
[Product] ID: 6, price = 999.09 (x1, 999.09)
----
```
Regardless of the `debug` option, the program will output the store analytics similar to the following:
``` 
Store analytics:
- orders processed: 5
- orders fulfilled successfully: 3
- total profits: 3936.07
- top 3 bestsellers:
  1) Product 3, 5 items sold
  2) Product 2, 1 items sold
  3) Product 6, 1 items sold
```

