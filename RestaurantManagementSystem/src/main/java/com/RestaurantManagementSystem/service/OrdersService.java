package com.RestaurantManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.RestaurantManagementSystem.exception.ResourceNotFoundException;
import com.RestaurantManagementSystem.model.Menu;
import com.RestaurantManagementSystem.model.OrderItem;
import com.RestaurantManagementSystem.model.Orders;
import com.RestaurantManagementSystem.repo.MenuRepository;
import com.RestaurantManagementSystem.repo.OrderItemRepository;
import com.RestaurantManagementSystem.repo.OrdersRepository;

@Service
public class OrdersService {
	@Autowired
	private OrdersRepository orderRepository;

	@Autowired
	private OrderItemRepository orderItemRepository;

	@Autowired
	private MenuRepository menuRepository;

	public Orders createOrder(Orders order) {
		// TODO Auto-generated method stub
		return orderRepository.save(order);
	}

	public List<Orders> getAllOrders() {
		// TODO Auto-generated method stub
		return orderRepository.findAll();
	}

	public Orders getOrderById(int id) {
		// TODO Auto-generated method stub

		return orderRepository.findById(id).orElse(null);
	}

	public Orders updateOrder(int id, Orders order) {
		// TODO Auto-generated method stub
		Orders existing = orderRepository.findById(id).orElse(null);
		if (existing != null) {
			existing.setCustomerName(order.getCustomerName());
			existing.setOrderTime(order.getOrderTime());
			return orderRepository.save(existing);
		}
		return null;
	}

	public void deleteOrder(int id) {
		// TODO Auto-generated method stub
		orderRepository.deleteById(id);
	}

	public OrderItem addItemToOrder(int orderId, int menuId, int qty) {
		// TODO Auto-generated method stub

		Orders order = orderRepository.findById(orderId)
				.orElseThrow(() -> new ResourceNotFoundException("Order id is incorrect"));

		Menu menu = menuRepository.findById(menuId)
				.orElseThrow(() -> new ResourceNotFoundException("Menu item does not exist"));

		OrderItem item = orderItemRepository.findByOrdersIdAndMenuId(orderId, menuId).orElse(null);

		if (item != null) {
			item.setQuantity(item.getQuantity() + qty);
		} else {
			item = new OrderItem();
			item.setOrders(order);
			item.setMenu(menu);
			item.setQuantity(qty);
		}

		return orderItemRepository.save(item);
	}

	public OrderItem updateItemQuantity(int orderId, int menuId, int qty) {
		// TODO Auto-generated method stub

		OrderItem item = orderItemRepository.findByOrdersIdAndMenuId(orderId, menuId).orElse(null);

		if (item == null)
			return null;

		item.setQuantity(qty);

		return orderItemRepository.save(item);
	}

	public void removeItemFromOrder(int orderId, int menuId) {
		// TODO Auto-generated method stub

		orderItemRepository.deleteByOrdersIdAndMenuId(orderId, menuId);
	}

	public List<OrderItem> getItemsOfOrder(int orderId) {
		// TODO Auto-generated method stub

		return orderItemRepository.findByOrdersId(orderId);
	}

}