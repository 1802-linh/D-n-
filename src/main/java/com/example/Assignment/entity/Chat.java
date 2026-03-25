package com.example.Assignment.entity;

import java.sql.Timestamp; // <--- đây là import đúng

public class Chat {
    private int id;
    private String maMon;
    private String userName;
    private String message;
    private Timestamp createdAt; // <--- java.sql.Timestamp

    public Chat() {}

    public Chat(int id, String maMon, String userName, String message, Timestamp createdAt) {
        this.id = id;
        this.maMon = maMon;
        this.userName = userName;
        this.message = message;
        this.createdAt = createdAt;
    }

    // getter & setter
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getMaMon() { return maMon; }
    public void setMaMon(String maMon) { this.maMon = maMon; }
    public String getUserName() { return userName; }
    public void setUserName(String userName) { this.userName = userName; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }
}
