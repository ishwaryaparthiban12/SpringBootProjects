package com.example.Admincrud;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AdminServices {
	@Autowired
	private AdminRepository repository;
	
	public List<Admin>getAllAdmin(){
	    return repository.findAll();
	}
//	Get 
	public Admin getAdminById(long id) {
		return repository.findById(id).orElse(null);
	}
//	POST (create)
	public   Admin saveAdmin(Admin admin){
		return repository.save(admin);
	}
// DELETE (Delete)
	public void deleteAdmin(long id) {
		repository.deleteById(id);
	}
// EDIT (UPDATE )
	public Admin  updateAdmin(long id,Admin adminDetails) {
		Admin admin=repository.findById(id).orElse(null);
		if(admin!=null) {
			admin.setName(adminDetails.getName());
			admin.setEmail(adminDetails.getEmail());
			admin.setPassword(adminDetails.getPassword());
			return repository.save(admin);
		}
		return null;
		}
}
				
				
				
			
			
			

		
	
		


