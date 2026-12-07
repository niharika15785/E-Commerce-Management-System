package service;

import java.util.ArrayList;
import model.Product;

public class ProductService {

    private ArrayList<Product> products = new ArrayList<>();

    public void addProduct(Product product) {
        products.add(product);
        System.out.println("Product added successfully!");
    }

    public void viewProducts() {
        if (products.isEmpty()) {
            System.out.println("No products available!");
            return;
        }

        for (Product product : products) {
            product.displayProduct();
            System.out.println("-------------------");
        }
    }

    public Product findProduct(int productId) {
        for (Product product : products) {
            if (product.getProductId() == productId) {
                return product;
            }
        }
        return null;
    }
}