package com.userapp.dao;

import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Repository;
import com.userapp.model.User;

@Repository
public class UserDAO {

	private List<User> users = new ArrayList<>();

	public void addUser(User user) {
		users.add(user);
	}

	public List<User> getUsers() {
		return users;
	}
}
