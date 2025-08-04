package com.vinebazaar.daoImp;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.vinebazaar.dao.VillageDAO;

public class VillageDAOImp implements VillageDAO {
    private Connection conn;

    public VillageDAOImp(Connection conn) {
        this.conn = conn;
    }

    @Override
    public List<String> getAllDeliveryVillages() {
        List<String> villages = new ArrayList<>();
        String sql = "SELECT DISTINCT village FROM admins"; 
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                villages.add(rs.getString("village"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return villages;
    }
}
