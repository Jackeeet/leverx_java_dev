# LeverX Java Development Course Homework

## Homework 3 - Adding reservation functionality

### Program Description

The program simulates a store by creating several customers who place orders or reservations on products
from the store's catalog.

When a customer places a reservation, the requested quantity becomes unavailable to other customers, but it is
kept in the warehouse. A customer may cancel a reservation, returning the reserved quantity to the available stock.
If a customer tries to reserve more items than are available in stock, the reservation is not placed.

When an order is placed and taken up for processing, if there's enough of the ordered product available (in stock and
not reserved), the order will be marked as `PROCESSED_FULFILLED`, and the required quantity of the product will be
removed from the warehouse. If an order can't be fulfilled because another customer's order/reservation for the same
product has already gone through, and the warehouse no longer has the required amount of items in stock, the order
will be marked as `PROCESSED_NOT_FULFILLED`, and no extra items will be removed from the warehouse.

### Program Behaviour

As soon as it's started, the program will fill the warehouse with a random number of items in the range
`[1, max number of products (default 10)]`, and then output their IDs, price, and random quantity
in the range `[1, max quantity (default 20)]`.

For example, if the program is run with the parameters `5` (customers), `3` (workers), `7` (max products), `100`
(max quantity), the output may be as following:

```
There are 7 products in the warehouse:
[Product] ID: 1, price = 979.94 (67)
[Product] ID: 2, price = 73.30 (70)
[Product] ID: 3, price = 42.56 (12)
[Product] ID: 4, price = 412.02 (66)
[Product] ID: 5, price = 688.38 (75)
[Product] ID: 6, price = 979.18 (82)
[Product] ID: 7, price = 574.37 (89)
```

Then, consumers will automatically start placing either reservations or orders. If a customer places a reservation,
after a while it may cancel it, returning the reserved stock to the warehouse. An order can't be cancelled.
At the same time as the customers are acting, order workers will process placed orders.
The output will be similar to the following:

``` 
Customer 5 placed an order for product 2 x35
Customer 3 placed an order for product 3 x6
Customer 4 placed an order for product 5 x30
Customer 1 placed an order for product 1 x27
[Worker 2] Order 6581811092 from customer 4 fulfilled
[Worker 1] Order 7316796780 from customer 1 fulfilled
[Worker 2] Order 4198935557 from customer 5 fulfilled
[Worker 3] Order 5441338816 from customer 3 fulfilled
Customer 2 placed a reservation for product 2 x23
Customer 2 cancelled a reservation for product 2 x23
```

After all the orders and reservations are processed, if the `debug` option was specified, the program will
output the state of the warehouse after processing the orders, and a list of sold products similar to the following:

``` 
----
Current warehouse status:
[Product] ID: 1, price = 979.94 (total: 40, available: 40, reserved: 0)
[Product] ID: 2, price = 73.30 (total: 35, available: 35, reserved: 0)
[Product] ID: 3, price = 42.56 (total: 6, available: 6, reserved: 0)
[Product] ID: 4, price = 412.02 (total: 66, available: 66, reserved: 0)
[Product] ID: 5, price = 688.38 (total: 45, available: 45, reserved: 0)
[Product] ID: 6, price = 979.18 (total: 82, available: 82, reserved: 0)
[Product] ID: 7, price = 574.37 (total: 89, available: 89, reserved: 0)
----
Sold products info:
[Product] ID: 1, price = 979.94 (x27, 26458.38)
[Product] ID: 2, price = 73.30 (x35, 2565.50)
[Product] ID: 3, price = 42.56 (x6, 255.36)
[Product] ID: 5, price = 688.38 (x30, 20651.40)
----
```

Regardless of the `debug` option, at the end the program will output the store analytics similar to the following:

``` 
Store analytics:
- orders processed: 4
- orders fulfilled successfully: 4
- total profits: 49930.64
- top 3 bestsellers: 
  1) Product 2, 35 items sold
  2) Product 5, 30 items sold
  3) Product 1, 27 items sold
```

