package com.RestaurantManagementSystem.model;

import java.time.LocalDateTime;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity

public class Orders {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)

	private int id;
	private String customerName;
	private LocalDateTime orderTime;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCustomerName() {
		return customerName;
	}

	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	public LocalDateTime getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(LocalDateTime orderTime) {
		this.orderTime = orderTime;
	}

	public Orders() {
		// TODO Auto-generated constructor stub
		
		
	}

	public Orders(String customerName, LocalDateTime orderTime) {
		super();

		this.customerName = customerName;
		this.orderTime = orderTime;
	}

	@Override
	public String toString() {
		return "Orders [id=" + id + ", customerName=" + customerName + ", orderTime=" + orderTime + "]";
	}

}
