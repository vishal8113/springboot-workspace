package com.coforge.training.productrestapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.coforge.training.productrestapi.model.Dealer;

//Repository for Dealer Registration & Login
public interface DealerRepository extends JpaRepository<Dealer, Long> {
	
}
