package com.virtusa.cab.service;

import java.util.List;

import com.virtusa.cab.dto.Customer;

public interface ICustomer {
	public String validateEmail(String email);
	public List<Customer> validateLogin(String email);
	public boolean availableCab(String type);
	public boolean bookCab(String cabid,int cid,String fname,String mobno);
	public boolean register(String name,String email,String pass,String mobno);
	public boolean showBookings(int cid);
	public boolean cancelBooking(int bid);
	
	
}
