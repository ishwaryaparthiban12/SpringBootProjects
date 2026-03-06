package com.example.PROJECTCRUD;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductServices {
	@Autowired
	private ProductRepository repository;
	
	public List<Product>getAllproducts(){
	    return repository.findAll();
	    }
//	Get (view product)
	public Product getproductById(int id) {
		return repository.findById(id).orElse(null);
	    }
//	POST (create product)
	public Product saveProduct(Product product){
		return repository.save(product);
		}
// DELETE (Delete product)
		public void deleteProduct(int id) {
			repository.deleteById(id);
		}
// EDIT (UPDATE PRODUCT)
		public Product updateProduct(int id,Product productDetails) {
			Product product=repository.findById(id).orElse(null);
			if(product!=null) {
				product.setName(productDetails.getName());
				product.setDescription(productDetails.getDescription());
				product.setPrice(productDetails.getPrice());
				product.setQuantity(productDetails.getQuantity());
				return repository.save(product);
			}
			return null;
				
				
				
			}
			
			
		}
		
	
		


