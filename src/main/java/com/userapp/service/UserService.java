package com.userapp.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.userapp.dao.UserDAO;
import com.userapp.model.User;

@Service
public class UserService {

	@Autowired
	private UserDAO dao;

	public void addUser(User user) {
		dao.addUser(user);
	}

	public List<User> getUsers() {
		return dao.getUsers();
	}
}
