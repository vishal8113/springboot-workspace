package com.coforge.training.productrestapi.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.coforge.training.productrestapi.model.Address;
import com.coforge.training.productrestapi.model.Dealer;
import com.coforge.training.productrestapi.service.DealerService;

@RestController
@RequestMapping(value = "/api")
public class DealerController {
	private final DealerService dservice;

	// DI Using Constructors -- generate constructors
	public DealerController(DealerService dservice) {
		super();
		this.dservice = dservice;
	}
	
	//Open PostMan, make a POST Request - http://localhost:8088/product-hive/api/register
		//Select body -> raw -> JSON 
		//Insert JSON Dealer object.
		@PostMapping("/register")
		public ResponseEntity<String> createDealer(@Validated @RequestBody Dealer dealer){
			try {
				Address address=dealer.getAddress(); //get data from secondary Table

				//Establish bi-directional Mapping
				address.setDealer(dealer);
				dealer.setAddress(address);

				Dealer registeredDealer=dservice.registerDealer(dealer); //save dealer details
				if(registeredDealer !=null) {
					return ResponseEntity.ok("Registration Successfull");
				}else {
					return ResponseEntity.badRequest().body("Registration Failed");
				}
			}catch(Exception e) {
				return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).
						body("An Error Occurred :"+e.getMessage());
			}
		}
}
