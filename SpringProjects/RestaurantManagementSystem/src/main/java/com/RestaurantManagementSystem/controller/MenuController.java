package com.RestaurantManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.RestaurantManagementSystem.model.Menu;
import com.RestaurantManagementSystem.service.MenuService;
@CrossOrigin(origins = "*") 
@RestController
@RequestMapping("/menu")
public class MenuController {
	@Autowired
	private MenuService menuService;

	@PostMapping("/add")
	public Menu addMenu(@RequestBody Menu menu) {
		return menuService.addMenu(menu);
	}

	@GetMapping("/getall")
	public List<Menu> getAll() {
		return menuService.getAll();
	}

	@GetMapping("/getbyid/{id}")
	public Menu getById(@PathVariable int id) {
		return menuService.getById(id);
	}

	@PutMapping("/update/{id}")
	public Menu updateMenu(@PathVariable int id, @RequestBody Menu menu) {
		return menuService.updateMenu(id, menu);
	}

	@DeleteMapping("/delete/{id}")
	public String deleteMenu(@PathVariable int id) {
		menuService.deleteMenu(id);
		return "Menu deleted successfully";
	}

}
