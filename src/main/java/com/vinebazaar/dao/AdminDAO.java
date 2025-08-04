package com.vinebazaar.dao;

import com.vinebazaar.model.Admin;
import java.util.List;

public interface AdminDAO {
    Admin login(String username, String password);

    // NEW METHODS
    Admin getAdminById(int id);
    List<String> getDistinctVillages();
    String getVillageByAdminId(int adminId);

}
