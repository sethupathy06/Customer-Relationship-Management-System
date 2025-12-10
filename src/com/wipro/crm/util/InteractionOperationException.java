package com.wipro.crm.util;

public class InteractionOperationException extends Exception {

	public  InteractionOperationException(String message){
       
		super(message);
	}
	@Override
	public String toString(){
		return "Customer not Available ";
	}
}
