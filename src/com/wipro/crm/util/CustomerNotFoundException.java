package com.wipro.crm.util;

public class CustomerNotFoundException extends Exception {
     
	public CustomerNotFoundException(String message){
		super(message);
	}
	public String toString(){
		return "Customer not found";
	}
}
