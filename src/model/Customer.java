package model;

public class Customer extends user {

    private String address;

    public Customer(int userId, String name, String email,
                    String password, String address) {

        super(userId, name, email, password, "Customer");

        this.address = address;
    }

    public String getAddress() {
        return address;
    }
}