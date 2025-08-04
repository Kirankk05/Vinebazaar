package com.vinebazaar.daoImp;

import com.vinebazaar.dao.AdminDAO;
import com.vinebazaar.model.Admin;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AdminDAOImp implements AdminDAO {

    private Connection getConnection() throws SQLException {
        String url = "jdbc:mysql://localhost:3306/vinebazaar";
        String user = "root";
        String pass = "root"; // replace with your actual DB password
        return DriverManager.getConnection(url, user, pass);
    }

    @Override
    public Admin login(String username, String password) {
        String sql = "SELECT * FROM admins WHERE username = ? AND password = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                Admin admin = new Admin();
                admin.setId(rs.getInt("id"));
                admin.setUsername(rs.getString("username"));
                admin.setPassword(rs.getString("password"));
                admin.setVillage(rs.getString("village"));
                return admin;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public Admin getAdminById(int id) {
        String sql = "SELECT * FROM admins WHERE id = ?";
        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                Admin admin = new Admin();
                admin.setId(rs.getInt("id"));
                admin.setUsername(rs.getString("username"));
                admin.setPassword(rs.getString("password"));
                admin.setVillage(rs.getString("village"));
                return admin;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    @Override
    public List<String> getDistinctVillages() {
        List<String> villages = new ArrayList<>();
        String sql = "SELECT DISTINCT village, id FROM admins ORDER BY village";

        try (Connection conn = getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                String village = rs.getString("village");
                int adminId = rs.getInt("id");
                villages.add(village + " (Admin ID: " + adminId + ")");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return villages;
    }
    @Override
    public String getVillageByAdminId(int adminId) {
        String village = null;
        String sql = "SELECT village FROM admins WHERE id = ?";

        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, adminId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                village = rs.getString("village");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }

        return village;
    }

}
