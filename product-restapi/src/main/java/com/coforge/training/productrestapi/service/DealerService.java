package com.coforge.training.productrestapi.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.coforge.training.productrestapi.model.Dealer;
import com.coforge.training.productrestapi.repository.DealerRepository;

@Service
public class DealerService {
	
	// DI Using Field
	@Autowired
	private DealerRepository drepo;
	
	public Dealer registerDealer(Dealer d) {
		return drepo.save(d);  //invokes pre-defined methods of JPA repo
	}
}
