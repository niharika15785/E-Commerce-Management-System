package model;

public class Admin extends user {

    public Admin(int userId, String name, String email, String password) {

        super(userId, name, email, password, "Admin");

    }
}