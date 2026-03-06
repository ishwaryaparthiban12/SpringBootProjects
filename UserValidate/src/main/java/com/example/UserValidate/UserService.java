package com.example.UserValidate;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {
	@Autowired
	private UserRepository repository;
	public boolean login(User user) {
		return repository.findByEmailAndPassword(user.getEmail(),user.getPassword()).isPresent();
	    }
	public User saveUser(User user) {
		if (!user.getPassword().equals(user.getConfirmPassword())) {
            throw new RuntimeException("Password and Confirm Password must match");
        }

        return repository.save(user);
    }
//get data
    public List<User> getAllUsers() {
        return repository.findAll();
    }
//    get data by Id
    public User getUserById(int id) {
        return repository.findById(id).orElse(null);
    }
//   Delete data
    public void deleteUser(int id) {
        repository.deleteById(id);
    }
//    Update data
    public User updateUser(int id,User updateuser) {
    	User newuser=repository.findById(id).orElse(null);
    	if(newuser!=null) {
			newuser.setName(updateuser.getName());
			newuser.setEmail(updateuser.getEmail());
			newuser.setPassword(updateuser.getPassword());
			newuser.setConfirmPassword(updateuser.getConfirmPassword());
			return repository.save(newuser);
		}
		return null;
    }
    
}
