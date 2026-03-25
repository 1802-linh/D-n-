package com.example.Assignment.entity;

public class Account {
    private int id;
    private String mssv;
    private String name;
    private String email;

    public Account() {
    }

    public Account(int id, String mssv, String name, String email) {
        this.id = id;
        this.mssv = mssv;
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMssv() {
        return mssv;
    }

    public void setMssv(String mssv) {
        this.mssv = mssv;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
