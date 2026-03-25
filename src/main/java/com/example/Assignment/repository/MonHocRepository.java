package com.example.Assignment.repository;

import com.example.Assignment.entity.MonHoc;
import com.example.Assignment.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

public class MonHocRepository {
    private Connection con=null;
    private PreparedStatement ps=null;
    private ResultSet rs=null;
    private String sql=null;
    public MonHocRepository (){con= DBConnect.getConnection();
    }
    public MonHoc findById(int id) {
        String sql = "SELECT * FROM MonHoc WHERE id = ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return new MonHoc(
                        rs.getInt("id"),
                        rs.getString("maMon"),
                        rs.getString("tenMon"),
                        rs.getString("phongChat")
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void update(MonHoc m) {
        String sql = "UPDATE MonHoc SET maMon=?, tenMon=?, phongChat=? WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, m.getMaMon());
            ps.setString(2, m.getTenMon());
            ps.setString(3, m.getPhongChat());
            ps.setInt(4, m.getId());
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public void delete(int id) {
        String sql = "DELETE FROM MonHoc WHERE id=?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, id);
            ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public ArrayList<MonHoc> getAll() {
        ArrayList<MonHoc> list = new ArrayList<>();
        String sql = "SELECT * FROM MonHoc";
        try {
            ps = con.prepareStatement(sql);
            rs = ps.executeQuery();

            while (rs.next()) {
                MonHoc m = new MonHoc(
                        rs.getInt("id"),
                        rs.getString("maMon"),
                        rs.getString("tenMon"),
                        rs.getString("phongChat")
                );
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list; // trả về danh sách
    }


    public void insert( String maMon, String tenMon, String phongChat) {
        String sql = "INSERT INTO MonHoc (maMon, tenMon, phongChat) VALUES (?, ?, ?)";

        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maMon);
            ps.setString(2, tenMon);
            ps.setString(3, phongChat);

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();

        }

    }
    public ArrayList<MonHoc> search(String keyword) {
        ArrayList<MonHoc> list = new ArrayList<>();
        String sql = "SELECT * FROM MonHoc WHERE maMon LIKE ? OR tenMon LIKE ? OR phongChat LIKE ?";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            String k = "%" + keyword + "%";
            ps.setString(1, k);
            ps.setString(2, k);
            ps.setString(3, k);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                MonHoc m = new MonHoc(
                        rs.getInt("id"),
                        rs.getString("maMon"),
                        rs.getString("tenMon"),
                        rs.getString("phongChat")
                );
                list.add(m);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return list;
    }

}
