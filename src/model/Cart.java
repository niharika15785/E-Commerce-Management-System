package model;

import java.util.ArrayList;

public class Cart {

    private ArrayList<CartItem> items;

    public Cart() {
        items = new ArrayList<>();
    }

    public void addToCart(Product product, int quantity) {

        for (CartItem item : items) {

            if (item.getProduct().getProductId() == product.getProductId()) {

                item.setQuantity(item.getQuantity() + quantity);
                return;
            }
        }

        items.add(new CartItem(product, quantity));
        System.out.println("Product added to cart successfully!");
    }

    public void viewCart() {

        if (items.isEmpty()) {
            System.out.println("Your cart is empty!");
            return;
        }

        double total = 0;

        for (CartItem item : items) {

            System.out.println(
                item.getProduct().getProductName()
                + " | Quantity: " + item.getQuantity()
                + " | Total: " + item.getTotalPrice()
            );

            total += item.getTotalPrice();
        }

        System.out.println("Cart Total: Rs." + total);
    }

    public void removeFromCart(int productId) {

        items.removeIf(item ->
            item.getProduct().getProductId() == productId
        );

        System.out.println("Cart updated!");
    }

    public double getTotal() {

        double total = 0;

        for (CartItem item : items) {
            total += item.getTotalPrice();
        }

        return total;
    }

    public ArrayList<CartItem> getItems() {
        return items;
    }

    public void clearCart() {
        items.clear();
    }
}