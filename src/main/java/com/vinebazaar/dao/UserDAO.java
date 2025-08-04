package com.vinebazaar.dao;

import java.util.List;

import com.vinebazaar.model.User;

public interface UserDAO {
	 boolean registerUser(User user);
	    User loginUser(String phone, String password);
	    User getUserById(int userId);
	    List<User> getAllUsers();

}
