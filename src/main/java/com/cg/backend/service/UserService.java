package com.cg.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.backend.entity.User;
import com.cg.backend.repository.UserRepository;

@Service
public class UserService {
	@Autowired
	UserRepository repo;

	// Get All Users
	public List<User> getAlluser() {

		List<User> list = repo.findAll();
		return list;
	}

	// Get User by id
	public User getUser(int id) {

		User user = repo.findById(id).get();
		return user;
	}

	// get user by email
	public User getUserbyemail(String u_email) {

		User u = repo.findUserbyu_email(u_email);
		return u;
	}

	// check email exists or not
	public boolean existsbyEmail(String u_email) {

		return repo.existsbyu_email(u_email);
	}

	// add user
	public void adduser(User user) {
		repo.save(user);
	}

	// Update user
	public void updatuser(User user, int id) {

		User u = repo.findById(id).get();
		u.setU_email(user.getU_email());
		u.setU_name(user.getU_name());
		u.setU_mob_number(user.getU_mob_number());
		u.setU_password(user.getU_password());
		u.setOrders(user.getOrders());

		repo.save(u);
	}

	// delete
	public void deleteUser(int id) {
		repo.deleteById(id);
	}

	// check login credentials
	public boolean validateloginCredentials(String email, String password) {
		if (email == null || password == null) {
			return false;
		}
		email = email.trim();
		password = password.trim();

		User user = repo.findUserbyu_email(email);
		if (user == null) {
			return false;
		}
		return user.getU_password().equals(password);
	}

}