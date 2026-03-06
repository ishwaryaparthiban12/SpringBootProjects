package com.example.Admincrud;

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

@RestController
@RequestMapping("/api/Admin")
	public class AdminController {
		@Autowired
		private AdminServices service;
		@GetMapping
		public List<Admin>getAllAdmin(){
			return service.getAllAdmin();
		}
//		view 
		@GetMapping("/{id}")
		public Admin getAdminById(@PathVariable long id ) {
			return service.getAdminById(id);
		}
//		Create 
		@PostMapping
		public Admin CreateAdmin(@RequestBody Admin admin) {
			return service.saveAdmin(admin);
		}
//		Delete 
		@DeleteMapping("/{id}")
		public String deleteProduct(@PathVariable long id) {
			service.deleteAdmin(id);
			return "Admin Deleted Successfully!!!";
			
		}
//		Edit 
		@PutMapping("/{id}")
		public Admin updateAdmin(@PathVariable long id,@RequestBody Admin adminDetails){
			return service.updateAdmin(id, adminDetails);
			
		}
		
		
		
		

	}


