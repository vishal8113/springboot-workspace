package com.coforge.training.productrestapi.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.aop.ThrowsAdvice;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.productrestapi.exception.ResourceNotFoundException;
import com.coforge.training.productrestapi.model.Product;
import com.coforge.training.productrestapi.service.ProductService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
/*Spring RestController annotation is used to create RESTful web services using Spring MVC. 
 * Spring RestController takes care of mapping request data to the defined request handler method. 
 * Once response body is generated from the handler method, it converts it to JSON or XML response.
 *  
 * @RestController indicates that this class handles HTTP requests and automatically 
 * serializes the results to JSON.
 * 
 * @RequestMapping - maps HTTP request with a path to a controller 
 * */
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping(value="/api")   //Base URL for this controller endpoints

public class ProductController {

	//Field Dependency Injection
	@Autowired
	private ProductService pservice;

	//Open PostMan, make a POST Request - http://localhost:8088/product-hive/api/products
	//Select body -> raw -> JSON 
	//Insert JSON product object.
	@PostMapping("/products")
	//	public Product saveproduct(@Validated @RequestBody Product product) {
	//		try {
	//			Product p=pservice.saveProduct(product);
	//			return p;
	//			
	//		} catch (Exception e) {
	//			e.printStackTrace();
	//			
	//			return null;
	//		}
	//		
	//		
	//	}

	public ResponseEntity<Product> saveProduct(@Validated @RequestBody Product product){

		try {

			Product p= pservice.saveProduct(product); //Invokes method in service layer

			return ResponseEntity.status(HttpStatus.CREATED).body(p);

		}

		catch(Exception e) {

			e.printStackTrace();

			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);

		}
	}

	@GetMapping("/products")
	public ResponseEntity<List<Product>> getAllProducts(){
		try {
			List<Product> products=pservice.listAll();//Invoke listAll() service method
			return ResponseEntity.ok(products);
		}
		catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(null);
		}

	}

	//Open PostMan/Browser, make a GET Request - http://localhost:8088/product-hive/api/products/1004
	//Exception handling is done with Custom Exceptions

	@GetMapping("/products/{pid}")
	public ResponseEntity<Product> getProductById(@PathVariable(value = "pid") Long pId) 
			throws ResourceNotFoundException{
		Product p = pservice.getSingleProduct(pId).orElseThrow(() ->
		new ResourceNotFoundException("Product Not Found for this Id : "+pId));

		return ResponseEntity.ok(p);
	}

	//Open PostMan, make a PUT Request - http://localhost:8088/product-hive/api/products/1004
	//Select body -> raw -> JSON 
	//Update JSON product object with new Values.


	@PutMapping("products/{pid}")
	public ResponseEntity<Product> updateProduct(@PathVariable(value = "pid") Long pId, @Validated @RequestBody Product p) throws ResourceNotFoundException {
		Product product=pservice.getSingleProduct(pId).
				orElseThrow(() -> new ResourceNotFoundException("Product Not Found for this Id :"+pId));
		//Update product with new values
		product.setBrand(p.getBrand());
		product.setMadein(p.getMadein());
		product.setName(p.getName());
		product.setPrice(p.getPrice());

		final Product updatedProduct=pservice.saveProduct(product); // invokes service layer method
		return ResponseEntity.ok().body(updatedProduct);
	}

	//Open PostMan, make a DELETE Request - http://localhost:8088/product-hive/api/products/1004
	@DeleteMapping("/products/{pid}")
	public ResponseEntity<Map<String, Boolean>> deleteProduct(@PathVariable(value = "pid") Long pId) 
			throws ResourceNotFoundException{
		pservice.getSingleProduct(pId).  // invokes service layer method
		orElseThrow(() -> new ResourceNotFoundException("Product Not Found for this Id :"+pId));

		pservice.deleteProduct(pId); // invokes service layer method

		Map<String,Boolean> response=new HashMap<>(); //Map Stores Data in key-value pairs
		response.put("Deleted", Boolean.TRUE);

		return ResponseEntity.ok(response);

	}
	
	// Flow
	
	// Client (POSTMAN/Browser) --> request --->FC --> Controller ---> Service --> Repository --> JPA --> DB(MySQL)
	
		// DB - Response --> JPA --> Repository --> Service ---> Controller ---> FC ---> PostMan/Browser
		
		
		
}
