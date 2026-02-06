package com.cg.backend.entity;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "Orders")
public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int o_id;
	private String o_name;
	private double o_price;
	private int o_quantity;
	private Date o_date;
	private double total_amount;

	@ManyToOne
	@JoinColumn(name = "user_u_id")
	private User user;

	public Orders() {

	}

	public Orders(int o_id, String o_name, double o_price, int o_quantity, Date o_date, double total_amount) {
		super();
		this.o_id = o_id;
		this.o_name = o_name;
		this.o_price = o_price;
		this.o_quantity = o_quantity;
		this.o_date = o_date;
		this.total_amount = total_amount;
	}

	public int getO_id() {
		return o_id;
	}

	public void setO_id(int o_id) {
		this.o_id = o_id;
	}

	public String getO_name() {
		return o_name;
	}

	public void setO_name(String o_name) {
		this.o_name = o_name;
	}

	public double getO_price() {
		return o_price;
	}

	public void setO_price(double o_price) {
		this.o_price = o_price;
	}

	public int getO_quantity() {
		return o_quantity;
	}

	public void setO_quantity(int o_quantity) {
		this.o_quantity = o_quantity;
	}

	public Date getO_date() {
		return o_date;
	}

	public void setO_date(Date o_date) {
		this.o_date = o_date;
	}

	public double getTotal_amount() {
		return total_amount;
	}

	public void setTotal_amount(double total_amount) {
		this.total_amount = total_amount;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public String toString() {
		return "Orders [o_id=" + o_id + ", o_name=" + o_name + ", o_price=" + o_price + ", o_quantity=" + o_quantity
				+ ", o_date=" + o_date + ", total_amount=" + total_amount + ", user=" + user + "]";
	}

}
