package com.example.demo3;

public class User {
    private int id;
    private String username;
    private String email;
    private String password;
    private String phone;
    private boolean is_active;

    public User() {
    }
    public User(int id, String username, String email, String password, String phone, boolean isActive){
        this.id = id;
        this.username = username;
        this.email = email;
        this.password = password;
        this.phone = phone;
        is_active = isActive;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public boolean isIs_active() {
        return is_active;
    }

    public void setIs_active(boolean is_active) {
        this.is_active = is_active;
    }
}
