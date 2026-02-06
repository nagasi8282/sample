package com.cg.backend.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "User")
public class User {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int u_id;
	private String u_name;
	private String u_email;
	private String u_password;
	private long u_mob_number;

	@OneToMany(mappedBy = "User", cascade = CascadeType.ALL)
	private List<Orders> orders;

	public User() {

	}

	public User(String u_email, String u_password) {
		super();

		this.u_email = u_email;
		this.u_password = u_password;

	}

	public int getU_id() {
		return u_id;
	}

	public void setU_id(int u_id) {
		this.u_id = u_id;
	}

	public String getU_name() {
		return u_name;
	}

	public void setU_name(String u_name) {
		this.u_name = u_name;
	}

	public String getU_email() {
		return u_email;
	}

	public void setU_email(String u_email) {
		this.u_email = u_email;
	}

	public String getU_password() {
		return u_password;
	}

	public void setU_password(String u_password) {
		this.u_password = u_password;
	}

	public long getU_mob_number() {
		return u_mob_number;
	}

	public void setU_mob_number(long u_mob_number) {
		this.u_mob_number = u_mob_number;
	}

	public List<Orders> getOrders() {
		return orders;
	}

	public void setOrders(List<Orders> orders) {
		this.orders = orders;
	}

	@Override
	public String toString() {
		return "User [u_id=" + u_id + ", u_name=" + u_name + ", u_email=" + u_email + ", u_password=" + u_password
				+ ", u_mob_number=" + u_mob_number + ", orders=" + orders + "]";
	}

}
