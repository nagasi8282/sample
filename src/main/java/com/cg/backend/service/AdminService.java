package com.cg.backend.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.backend.entity.Admin;
import com.cg.backend.repository.AdminRepository;

@Service
public class AdminService {
	
	@Autowired
	AdminRepository repo;
	
	public void addAdmin(Admin admin) {
		repo.save(admin);
	}
	
	public void delete(int id) {
		repo.deleteById(id);
	}
	
	public List<Admin> getAll(){
		List<Admin> admins=repo.findAll();
		return admins;
	}
	
	public Admin getAdmin(int id) {
		Admin admin=repo.findById(id).get();
		return admin;
	}
	public void updateAdmin(Admin admin , int id) {
		Admin a =repo.findById(id).get();
		a.setA_name(admin.getA_name());
		a.setA_email(admin.getA_email());
		a.setA_password(admin.getA_password());
		
		repo.save(a);		
	}
	//get details by email
	public Admin getbyAdminEmail(String email) {
		Admin a=repo.findbyAdminEmail(email);
		return a;
	}
	
	public boolean validationLoginCredentails(String email,String password) {
		Admin admin=repo.findbyAdminEmail(email);
		if(admin!=null&&admin.getA_password().equals(password)) {
			return true;
		}
		return false;
	}

}
