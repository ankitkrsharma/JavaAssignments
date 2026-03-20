package com.RestaurantManagementSystem.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RestaurantManagementSystem.model.OrderItem;
import com.RestaurantManagementSystem.model.Orders;
import com.RestaurantManagementSystem.service.OrdersService;

@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("orders")
public class OrdersController {

	private final OrdersService orderService;

	public OrdersController(OrdersService orderService) {
		this.orderService = orderService;
	}

	@PostMapping("/add")
	public Orders createOrder(@RequestBody Orders order) {
		return orderService.createOrder(order);
	}

	@GetMapping("/getall")
	public List<Orders> getAllOrders() {
		return orderService.getAllOrders();
	}

	@GetMapping("/getbyid/{id}")
	public Orders getOrderById(@PathVariable int id) {
		return orderService.getOrderById(id);
	}

	@PutMapping("/update/{id}")
	public Orders updateOrder(@PathVariable int id, @RequestBody Orders order) {
		return orderService.updateOrder(id, order);
	}

	@DeleteMapping("/delete/{id}")
	public void deleteOrder(@PathVariable int id) {
		orderService.deleteOrder(id);
	}

	@PostMapping("/{orderId}/items/{menuId}/{qty}")
	public OrderItem addItem(@PathVariable int orderId,
	                         @PathVariable int menuId,
	                         @PathVariable int qty) {
		return orderService.addItemToOrder(orderId, menuId, qty);
	}

	@PutMapping("/{orderId}/items/{menuId}/{qty}")
	public OrderItem updateItem(@PathVariable int orderId,
	                            @PathVariable int menuId,
	                            @PathVariable int qty) {
		return orderService.updateItemQuantity(orderId, menuId, qty);
	}

	@DeleteMapping("/{orderId}/items/{menuId}")
	public void removeItem(@PathVariable int orderId,
	                       @PathVariable int menuId) {
		orderService.removeItemFromOrder(orderId, menuId);
	}

	@GetMapping("/{orderId}/items")
	public List<OrderItem> getItems(@PathVariable int orderId) {
		return orderService.getItemsOfOrder(orderId);
	}
}