package com.coforge.training.productrestapi.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;

// Model class for Registration of Users Address fields

@NoArgsConstructor
@RequiredArgsConstructor
@Data
@Entity
public class Address {
	
	@Id  //primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY) //Auto Numbering from 1
    private Long addressId;
	
	private @NonNull String street;
	private @NonNull String city;
	private  int pincode;
	
	/* Foreign key Relationship */
	@OneToOne // One-One Mapping
	@JoinColumn(name = "dealer_id") // Foreign key field
	private Dealer dealer; // Reference class object

	public Address(@NonNull String street, @NonNull String city, int pincode) {
		super();
		this.street = street;
		this.city = city;
		this.pincode = pincode;
	}
	
	
}
