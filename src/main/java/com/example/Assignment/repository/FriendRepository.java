package com.example.Assignment.repository;

import com.example.Assignment.entity.Friend;
import com.example.Assignment.util.DBConnect;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;


public class FriendRepository {

    private Connection con;

    public FriendRepository() {
        con = DBConnect.getConnection();
    }


    public List<Friend> getAll() {
        List<Friend> list = new ArrayList<>();
        String sql = "SELECT * FROM Friends";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Friend f = new Friend();
                f.setId(rs.getInt("id"));
                f.setName(rs.getString("name"));
                f.setMssv(rs.getString("mssv"));
                f.setStatus(rs.getString("status"));
                list.add(f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm bạn bè
    public void insert(Friend f) {
        String sql = "INSERT INTO Friends (name, mssv, status) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, f.getName());
            ps.setString(2, f.getMssv());
            ps.setString(3, f.getStatus());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public Friend getById(int id) {
        String sql = "SELECT * FROM Friends WHERE id = ?";
        Friend f = null;

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                f = new Friend();
                f.setId(rs.getInt("id"));
                f.setName(rs.getString("name"));
                f.setMssv(rs.getString("mssv"));
                f.setStatus(rs.getString("status"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return f;
    }


    public void update(Friend f) {
        String sql = "UPDATE Friends SET name = ?, mssv = ?, status = ? WHERE id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, f.getName());
            ps.setString(2, f.getMssv());
            ps.setString(3, f.getStatus());
            ps.setInt(4, f.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


    public void delete(int id) {
        String sql = "DELETE FROM Friends WHERE id = ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public List<Friend> search(String keyword) {
        List<Friend> list = new ArrayList<>();
        String sql = "SELECT * FROM Friends WHERE name LIKE ? OR mssv LIKE ?";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, "%" + keyword + "%");
            ps.setString(2, "%" + keyword + "%");

            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Friend f = new Friend();
                f.setId(rs.getInt("id"));
                f.setName(rs.getString("name"));
                f.setMssv(rs.getString("mssv"));
                f.setStatus(rs.getString("status"));
                list.add(f);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
