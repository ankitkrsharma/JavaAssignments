package com.RestaurantManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.RestaurantManagementSystem.exception.ResourceNotFoundException;
import com.RestaurantManagementSystem.model.Menu;
import com.RestaurantManagementSystem.repo.MenuRepository;

@Service
public class MenuService {

	@Autowired
	private MenuRepository menuRepositary;

	public Menu addMenu(Menu menu) {
		// TODO Auto-generated method stub
		return menuRepositary.save(menu);
	}

	public List<Menu> getAll() {
		// TODO Auto-generated method stub
		return menuRepositary.findAll();
	}

	public Menu getById(int id) {
		return menuRepositary.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Menu not found with id: " + id));
	}

	public Menu updateMenu(int id, Menu menu) {
		// TODO Auto-generated method stub

		Menu existingMenu = menuRepositary.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Menu not found with id: " + id));
		existingMenu.setItemName(menu.getItemName());
		existingMenu.setPrice(menu.getPrice());

		return menuRepositary.save(existingMenu);
	}

	public void deleteMenu(int id) {
		// TODO Auto-generated method stub

		Menu menu = menuRepositary.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Menu not found with id " + id));

		menuRepositary.deleteById(id);

	}

}
