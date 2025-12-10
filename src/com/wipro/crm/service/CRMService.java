package com.wipro.crm.service;

import java.util.ArrayList;

import com.wipro.crm.entity.Customer;
import com.wipro.crm.entity.Interaction;
import com.wipro.crm.util.CustomerExistsException;
import com.wipro.crm.util.CustomerNotFoundException;
import com.wipro.crm.util.InteractionOperationException;

public class CRMService {
  		
	 private ArrayList<Customer> Customers;
	 private ArrayList<Interaction> Interactions;
	 
	public CRMService(ArrayList<Customer> customers, ArrayList<Interaction> interactions) {
		super();
		Customers = customers;
		Interactions = interactions;
	}
	 
	public void addCustomer(Customer customer) throws CustomerExistsException{
		for(Customer C : Customers){
			if(C.getCustomerId().equals(customer.getCustomerId())){
				throw new CustomerExistsException("Customer id"+ customer.getCustomerId());
			}
		}
		Customers.add(customer);
	 
	}
	
	public Customer searchCustomer(String customerId)throws CustomerNotFoundException{
		for(Customer c:Customers){
			if(c.getCustomerId().equals(customerId)){
				return c;
			}
		}
		throw new CustomerNotFoundException("Customer Id"+customerId);
		
	}
	
	public  void updateCustomerStatus(String CustomerId,String newStatus) throws CustomerNotFoundException{
		for(Customer c:Customers){
			if(c.getCustomerId().equals(CustomerId)){
			   c.setStatus(newStatus);
			   return ;
			}
		}
		throw new CustomerNotFoundException("Customer Id" +CustomerId);
		
	}
	
	public void logInteraction(String customerId,String date,String notes)throws InteractionOperationException{
		
		if(notes==null ||notes.trim().isEmpty()){
		   throw  new InteractionOperationException("Notes can't be Empty");
		}
		boolean cust = false;
		for(Customer c:Customers){
			if(c.getCustomerId().equals(customerId)){
				cust = true;
				break;
			}
		}
			
		if(!cust){
			throw new InteractionOperationException("Customer Not Available");
		}
		String interactionId =" Int" +(Interactions.size()+1); 
		Interaction Int = new Interaction(interactionId,customerId,date,notes);
        Interactions.add(Int);
	}
	
	
	public ArrayList<Interaction> getCustomerInteraction(String customerId) {
		ArrayList <Interaction> list = new ArrayList<>();
		for(Interaction inter : Interactions){
			if(inter.getCustomerId().equals(customerId)){
				list.add(inter);
			}
		}
		return list;
	}
	
	public void deleteCustomer(String customerId) throws CustomerNotFoundException{
		Customer cust = null;
		for(Customer c:Customers){
			if(c.getCustomerId().equals(customerId)){
				cust = c;
				break;
			}
		}
		if(cust == null){
			throw new CustomerNotFoundException("CustomerId:"+customerId);
		}
		Customers.remove(cust);
		
		for(Interaction in :Interactions){
			if(in.getInteractionId().equals(Interactions)){
				Interactions.remove(in);
			}
		}
	}
	public void displayAllCustomers() {
		if(Customers.isEmpty()){
			System.out.print("No Customer Available");
			return;
		}
		for(Customer c:Customers){
			System.out.println("CustomerId:" +c.getCustomerId());
			System.out.println("Name:" +c.getName());
			System.out.println("Email:" +c.getEmail());
			System.out.println("Status:" +c.getStatus());
		}
	}
}
