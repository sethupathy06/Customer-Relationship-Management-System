package com.wipro.crm.util;

public class CustomerExistsException extends Exception {
		   
	 public CustomerExistsException(String message){
		 super(message);
	 }
	 @Override
	 public String toString(){
		return "Customer already exists";
		 
	 }
}
