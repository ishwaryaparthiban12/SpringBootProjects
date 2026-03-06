package com.example.Admincrud;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository

	
	public interface AdminRepository extends JpaRepository<Admin, Long> {
	
}
