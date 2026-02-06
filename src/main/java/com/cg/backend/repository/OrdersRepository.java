package com.cg.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.cg.backend.entity.Orders;
import com.cg.backend.entity.User;

@Repository
public interface OrdersRepository extends JpaRepository<Orders, Integer> {

	public List<Orders> findOrderbyUser(User user);
}
