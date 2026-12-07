package model;

import java.util.ArrayList;

public class Order {

    private int orderId;
    private Customer customer;
    private ArrayList<CartItem> items;
    private double totalAmount;
    private String paymentMethod;
    private String status;

    public Order(int orderId, Customer customer,
                 ArrayList<CartItem> items,
                 double totalAmount, String paymentMethod) {

        this.orderId = orderId;
        this.customer = customer;
        this.items = new ArrayList<>(items);
        this.totalAmount = totalAmount;
        this.paymentMethod = paymentMethod;
        this.status = "Placed";
    }

    public void displayOrder() {

        System.out.println("\n----- ORDER DETAILS -----");
        System.out.println("Order ID: " + orderId);
        System.out.println("Customer: " + customer.getName());

        for (CartItem item : items) {
            System.out.println(
                item.getProduct().getProductName()
                + " | Quantity: " + item.getQuantity()
            );
        }

        System.out.println("Total Amount: Rs." + totalAmount);
        System.out.println("Payment Method: " + paymentMethod);
        System.out.println("Order Status: " + status);
    }
}