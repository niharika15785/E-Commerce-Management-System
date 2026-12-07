package service;

import java.util.ArrayList;
import model.Customer;

public class CustomerService {

    private ArrayList<Customer> customers = new ArrayList<>();

    public void addCustomer(Customer customer) {
        customers.add(customer);
        System.out.println("Customer registered successfully!");
    }

    public Customer findCustomer(int userId) {
        for (Customer customer : customers) {
            if (customer.getUserId() == userId) {
                return customer;
            }
        }
        return null;
    }

    public void viewCustomers() {
        if (customers.isEmpty()) {
            System.out.println("No customers registered!");
            return;
        }

        for (Customer customer : customers) {
            System.out.println("Customer ID: " + customer.getUserId());
            System.out.println("Name: " + customer.getName());
            System.out.println("Email: " + customer.getEmail());
            System.out.println("Address: " + customer.getAddress());
            System.out.println("--------------------");
        }
    }
}