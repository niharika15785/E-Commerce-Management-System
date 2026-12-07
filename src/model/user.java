package model;

public class user {

    private int userId;
    private String name;
    private String email;
    private String password;
    private String role;

    public user(int userId, String name, String email,
                String password, String role) {

        this.userId = userId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public int getUserId() {
        return userId;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getRole() {
        return role;
    }
}