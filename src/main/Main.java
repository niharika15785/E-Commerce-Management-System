package main;

import java.util.Scanner;

import model.*;
import service.*;
import payment.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService ps = new ProductService();
        CustomerService cs = new CustomerService();
        OrderService os = new OrderService();

        Cart cart = new Cart();
        Customer customer = null;

        ps.addProduct(new Electronics(1, "Laptop", 50000, 5));
        ps.addProduct(new Clothing(2, "T-Shirt", 500, 20));
        ps.addProduct(new Grocery(3, "Rice", 1000, 10));

        int choice = 0;

        do {
            System.out.println("\n===== E-COMMERCE MANAGEMENT SYSTEM =====");
            System.out.println("1. Register Customer");
            System.out.println("2. View Products");
            System.out.println("3. Add Product to Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Remove Product");
            System.out.println("6. Place Order");
            System.out.println("7. View Orders");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

            case 1:
                sc.nextLine();

                System.out.print("Customer ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Name: ");
                String name = sc.nextLine();

                System.out.print("Email: ");
                String email = sc.nextLine();

                System.out.print("Password: ");
                String password = sc.nextLine();

                System.out.print("Address: ");
                String address = sc.nextLine();

                customer = new Customer(id, name, email, password, address);

                cs.addCustomer(customer);
                break;

            case 2:
                ps.viewProducts();
                break;

            case 3:
                ps.viewProducts();

                System.out.print("Enter Product ID: ");
                int pid = sc.nextInt();

                Product product = ps.findProduct(pid);

                if (product != null) {
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();

                    if (qty > 0 && qty <= product.getQuantity()) {
                        cart.addToCart(product, qty);
                    } else {
                        System.out.println("Invalid quantity!");
                    }
                } else {
                    System.out.println("Product not found!");
                }
                break;

            case 4:
                cart.viewCart();
                break;

            case 5:
                System.out.print("Enter Product ID: ");
                int rid = sc.nextInt();
                cart.removeFromCart(rid);
                break;

            case 6:
                if (customer == null) {
                    System.out.println("Please register first!");
                    break;
                }

                System.out.println("1. UPI");
                System.out.println("2. Card");
                System.out.println("3. Cash on Delivery");

                System.out.print("Select payment: ");
                int p = sc.nextInt();

                Payment payment;
                String method;

                if (p == 1) {
                    payment = new UpiPayment();
                    method = "UPI";
                } else if (p == 2) {
                    payment = new CardPayment();
                    method = "Card";
                } else if (p == 3) {
                    payment = new CashPayment();
                    method = "Cash on Delivery";
                } else {
                    System.out.println("Invalid payment option!");
                    break;
                }

                os.placeOrder(customer, cart, payment, method);
                break;

            case 7:
                os.viewOrders();
                break;

            case 8:
                System.out.println("Thank you!");
                break;

            default:
                System.out.println("Invalid choice!");
            }

        } while (choice != 8);

        sc.close();
    }
}