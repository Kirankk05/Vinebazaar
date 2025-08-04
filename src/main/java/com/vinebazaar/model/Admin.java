package com.vinebazaar.model;

public class Admin {
    private int id;
    private String username;
    private String password;
    private String village;

    public Admin() {}

    public Admin(int id, String username, String password, String village) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.village = village;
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

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getVillage() {
        return village;
    }

    public void setVillage(String village) {
        this.village = village;
    }
}
