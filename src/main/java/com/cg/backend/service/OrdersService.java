package com.cg.backend.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.backend.entity.Orders;
import com.cg.backend.entity.User;
import com.cg.backend.repository.OrdersRepository;

@Service
public class OrdersService {

	@Autowired
	OrdersRepository repo;

	// save orders
	public void saveOrder(Orders orders) {
		repo.save(orders);
	}

	// update orders
	public void updateOrders(int id, Orders orders) {
		Orders o = repo.findById(id).get();
		o.setO_name(orders.getO_name());
		o.setO_price(orders.getO_price());
		o.setO_quantity(orders.getO_quantity());
		o.setO_date(orders.getO_date());
		o.setTotal_amount(orders.getTotal_amount());
		repo.save(o);
	}

	// delete orders
	public void deleteOrders(int id) {
		repo.deleteById(id);
	}

	// get all orders
	public List<Orders> getallOders() {
		List<Orders> orders = repo.findAll();
		return orders;
	}

	// get order by user
	public List<Orders> getOrderbyUser(User user) {
		return repo.findOrderbyUser(user);
	}

	// get order by id
	public Orders getOrdersbyid(int id) {
		Orders o = repo.findById(id).get();
		return o;
	}

}
