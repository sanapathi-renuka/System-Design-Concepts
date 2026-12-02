/*
Composition example: strong WHOLE-PART relationship
E-Commerce Application - Order - OrderItem Relationship
*/

import java.util.*;

class Product {
    private int productId;
    private String name;
    private double price;

    public Product(int productId, String name,
            double price) {
        this.productId = productId;
        this.name = name;
        this.price = price;
    }

    public String getName() {
        return name;
    }

    public int getProductId() {
        return productId;
    }

    public double getPrice() {
        return price;
    }
}

class OrderItem {
    private Product product;
    private int quantity;
    private double purchasePrice;

    public OrderItem(Product product, int quantity) {
        this.product = product;
        this.quantity = quantity;

        // Capture price at purchase time
        this.purchasePrice = product.getPrice();
    }

    public double getSubtotal() {
        return quantity * purchasePrice;
    }

    public String getDetails() {
        return product.getName() +
                " | Quantity: " + quantity +
                " | Subtotal: " + getSubtotal();
    }

    public int getProductId() {
        return product.getProductId();
    }
}

class Order {
    private int orderId;
    private List<OrderItem> items;
    private long totalAmount;

    public Order(int orderId) {
        this.orderId = orderId;
        this.items = new ArrayList<>();
    }

    // Order controls OrderItem creation
    public void addItem(Product product, int quantity) {

        if (quantity <= 0) {
            throw new IllegalArgumentException(
                    "Quantity must be positive");
        }

        OrderItem item = new OrderItem(product, quantity);

        items.add(item);
        totalAmount += item.getSubtotal();
    }

    public void removeItem(int productId) {
        for (OrderItem item : items) {
            if (item.getProductId() == productId) {
                items.remove(item);
                totalAmount -= item.getSubtotal();
                return;
            }
        }
    }

    public void displayOrder() {
        System.out.println("Order ID: " + orderId);

        for (OrderItem item : items) {
            System.out.println(item.getDetails());
        }

        System.out.println(
                "Total: " + totalAmount);
        System.out.println();
    }
}

public class CompositeImplementation {
    public static void main(String[] args) {

        // Products exist independently
        Product laptop = new Product(101, "Laptop", 60000);

        Product mouse = new Product(102, "Mouse", 1000);

        // Create an order
        Order order = new Order(1041);

        // Order creates its own OrderItems
        order.addItem(laptop, 2);
        order.addItem(mouse, 1);

        order.displayOrder();

        // remove
        order.removeItem(102);

        order.displayOrder();

        order.addItem(laptop, 0);
    }
}

/*
 * OUTPUT:
 * ------
 * 
 * Order ID: 1041
 * Laptop | Quantity: 2 | Subtotal: 120000.0
 * Mouse | Quantity: 1 | Subtotal: 1000.0
 * Total: 121000
 * 
 * Order ID: 1041
 * Laptop | Quantity: 2 | Subtotal: 120000.0
 * Total: 120000
 * 
 * Exception in thread "main" java.lang.IllegalArgumentException: Quantity must
 * be positive
 * at Order.addItem(CompositeImplementation.java:71)
 * at CompositeImplementation.main(CompositeImplementation.java:131)
 */