package com.example.UserValidate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
public class UserController {
@Autowired
    private  UserService service;
@PostMapping("/login")
    public String login(@RequestBody User user) {
	    return service.login(user)? " LOGIN SUCCESS" : " LOGIN FAIL";
    }


// CREATE
    @PostMapping("/add")
    public User addUser(@Valid  @RequestBody User user) {
        return service.saveUser(user);
    }

    // READ ALL
    @GetMapping("/all")
    public List<User> getUsers() {
        return service.getAllUsers();
    }

    // READ BY ID
    @GetMapping("/{id}")
    public User getUser(@PathVariable int id) {
        return service.getUserById(id);
    }

    // DELETE
    @DeleteMapping("/delete/{id}")
    public String deleteUser(@PathVariable int id) {
        service.deleteUser(id);
        return "User Deleted Successfully";
    }
//    UPDATE
    @PutMapping("/update/{id}")
	public User updateuser(@PathVariable int id,@RequestBody User user){
		return service.updateUser(id, user);
		
	}
}
