package model;

public class Electronics extends Product {

    public Electronics(int productId, String productName,
                       double price, int quantity) {

        super(productId, productName, price, quantity, "Electronics");
    }
}