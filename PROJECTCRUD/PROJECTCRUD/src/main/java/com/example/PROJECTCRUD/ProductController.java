package com.example.PROJECTCRUD;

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
@RequestMapping("/api/products")
public class ProductController {
	@Autowired
	private ProductServices service;
	@GetMapping
	public List<Product>getAllproducts(){
		return service.getAllproducts();
	}
//	view Product
	@GetMapping("/{id}")
	public Product getproductById(@PathVariable int id ) {
		return service.getproductById(id);
	}
//	Create PRODUCT
	@PostMapping
	public Product CreateProduct(@RequestBody Product product) {
		return service.saveProduct(product);
	}
//	Delete Product
	@DeleteMapping("/{id}")
	public String deleteProduct(@PathVariable int id) {
		service.deleteProduct(id);
		return "Product Deleted Successfully!!!";
		
	}
//	Edit product
	@PutMapping("/{id}")
	public Product updateProduct(@PathVariable int id,@RequestBody Product productDetails){
		return service.updateProduct(id, productDetails);
		
	}
	
	
	
	

}
