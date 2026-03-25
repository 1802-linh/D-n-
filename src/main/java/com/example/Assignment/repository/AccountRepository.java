package com.example.Assignment.repository;

import com.example.Assignment.entity.Account;
import com.example.Assignment.util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AccountRepository {

    private Connection con;

    public AccountRepository() {
        con = DBConnect.getConnection();
    }


    public Account getFirst() {
        String sql = "SELECT TOP 1 * FROM Accounts";
        Account a = null;

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                a = new Account();
                a.setId(rs.getInt("id"));
                a.setMssv(rs.getString("mssv"));
                a.setName(rs.getString("name"));
                a.setEmail(rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return a;
    }

    // ================== BÀI 1: DANH SÁCH ACCOUNT ==================
    public List<Account> getAll() {
        List<Account> list = new ArrayList<>();
        String sql = "SELECT * FROM Accounts";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Account a = new Account();
                a.setId(rs.getInt("id"));
                a.setMssv(rs.getString("mssv"));
                a.setName(rs.getString("name"));
                a.setEmail(rs.getString("email"));
                list.add(a);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // ================== LẤY THEO ID ==================
    public Account getById(int id) {
        String sql = "SELECT * FROM Accounts WHERE id = ?";
        Account a = null;

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                a = new Account();
                a.setId(rs.getInt("id"));
                a.setMssv(rs.getString("mssv"));
                a.setName(rs.getString("name"));
                a.setEmail(rs.getString("email"));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return a;
    }

    // ================== THÊM ==================
    public void insert(Account a) {
        String sql = "INSERT INTO Accounts (mssv, name, email) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, a.getMssv());
            ps.setString(2, a.getName());
            ps.setString(3, a.getEmail());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================== CẬP NHẬT ==================
    public void update(Account a) {
        String sql = "UPDATE Accounts SET mssv = ?, name = ?, email = ? WHERE id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, a.getMssv());
            ps.setString(2, a.getName());
            ps.setString(3, a.getEmail());
            ps.setInt(4, a.getId());

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // ================== XÓA ==================
    public void delete(int id) {
        String sql = "DELETE FROM Accounts WHERE id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
