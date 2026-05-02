package com.rest_template.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.rest_template.dto.User;
import com.rest_template.entity.Todos;
import com.rest_template.server.UserService;

@RestController
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserService userService;
	
	@GetMapping("/{id}")
	public User getUser(@PathVariable Long id) {
		return userService.getUser(id);
	}
	
	  // Save data into DB
    @PostMapping("/save")
    public ResponseEntity<Todos> saveToDb(@RequestBody User user) {

        Todos saved = userService.saveDb(user);

        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
	
	@GetMapping("/all")
	public List<User> getAll(){
		return userService.getAll();
	}
}
