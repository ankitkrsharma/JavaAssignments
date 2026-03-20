package com.RestaurantManagementSystem.repo;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.RestaurantManagementSystem.model.OrderItem;
import com.RestaurantManagementSystem.model.Orders;

@Repository
public interface OrderItemRepository extends JpaRepository<OrderItem, Integer>{

	Optional<OrderItem> findByOrdersIdAndMenuId(int orderId, int menuId);

	void deleteByOrdersIdAndMenuId(int orderId, int menuId);

	List<OrderItem> findByOrdersId(int orderId);
	

}
