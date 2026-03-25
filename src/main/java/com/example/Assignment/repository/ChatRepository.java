package com.example.Assignment.repository;

import com.example.Assignment.entity.Chat;
import com.example.Assignment.util.DBConnect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ChatRepository {
    private Connection con = DBConnect.getConnection();

    // Lấy tất cả tin nhắn của 1 môn
    public List<Chat> getMessagesByMon(String maMon) {
        List<Chat> list = new ArrayList<>();
        String sql = "SELECT * FROM Chat WHERE maMon = ? ORDER BY createdAt ASC";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, maMon);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                list.add(new Chat(
                        rs.getInt("id"),
                        rs.getString("maMon"),
                        rs.getString("userName"),
                        rs.getString("message"),
                        rs.getTimestamp("createdAt")
                ));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    // Thêm tin nhắn mới
    public void insert(Chat chat) {
        String sql = "INSERT INTO Chat (maMon, userName, message) VALUES (?, ?, ?)";
        try {
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, chat.getMaMon());
            ps.setString(2, chat.getUserName());
            ps.setString(3, chat.getMessage());
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
