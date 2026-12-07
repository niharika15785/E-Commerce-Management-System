package service;

import java.util.ArrayList;
import model.*;
import payment.Payment;

public class OrderService {

    private ArrayList<Order> orders = new ArrayList<>();
    private int orderId = 1;

    public Order placeOrder(Customer customer, Cart cart,
                            Payment payment, String paymentMethod) {

        if (cart.getItems().isEmpty()) {
            System.out.println("Your cart is empty!");
            return null;
        }

        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();

            if (item.getQuantity() > product.getQuantity()) {
                System.out.println("Insufficient stock!");
                return null;
            }
        }

        double total = cart.getTotal();

        payment.pay(total);

        for (CartItem item : cart.getItems()) {
            Product product = item.getProduct();
            product.setQuantity(
                product.getQuantity() - item.getQuantity()
            );
        }

        Order order = new Order(
            orderId++, customer, cart.getItems(), total, paymentMethod
        );

        orders.add(order);
        cart.clearCart();

        System.out.println("Order placed successfully!");

        return order;
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders available!");
            return;
        }

        for (Order order : orders) {
            order.displayOrder();
        }
    }
}