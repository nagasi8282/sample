package com.cg.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.backend.entity.User;

@Repository
public interface UserRepository extends JpaRepository<User, Integer> {

	public User findUserbyu_email(String u_email);

	public boolean existsbyu_email(String u_email);
}
