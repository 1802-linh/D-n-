package com.example.Assignment.entity;

public class MonHoc {
    private int id;
    private String maMon;
    private String tenMon;
    private String phongChat;

    public MonHoc() {}

    public MonHoc(int id, String maMon, String tenMon, String phongChat) {
        this.id = id;
        this.maMon = maMon;
        this.tenMon = tenMon;
        this.phongChat = phongChat;
    }

    // GETTER – SETTER
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getMaMon() { return maMon; }
    public void setMaMon(String maMon) { this.maMon = maMon; }

    public String getTenMon() { return tenMon; }
    public void setTenMon(String tenMon) { this.tenMon = tenMon; }

    public String getPhongChat() { return phongChat; }
    public void setPhongChat(String phongChat) { this.phongChat = phongChat; }
}
