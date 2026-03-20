package com.RestaurantManagementSystem.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

@Entity
public class OrderItem {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;

	private int quantity;

	@ManyToOne
	private Orders orders;

	@ManyToOne
	private Menu menu;

	public OrderItem() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String toString() {
		return "OrderItemService [id=" + id + ", quantity=" + quantity + ", orders=" + orders + ", menu=" + menu + "]";
	}

	public OrderItem(int quantity, Orders orders, Menu menu) {
		super();
		
		this.quantity = quantity;
		this.orders = orders;
		this.menu = menu;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getQuantity() {
		return quantity;
	}

	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}

	public Orders getOrders() {
		return orders;
	}

	public void setOrders(Orders orders) {
		this.orders = orders;
	}

	public Menu getMenu() {
		return menu;
	}

	public void setMenu(Menu menu) {
		this.menu = menu;
	}

}
