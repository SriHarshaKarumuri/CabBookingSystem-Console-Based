package com.virtusa.cab.service;

public interface IDisplayer {
	
	public void welcome(String email);
	public void cabs(String cabid,String cabname,String status,String type);
	public void nocabs(String type);
	public void bookings(int bid,int cid,String fname,String mobno,String cab_id,String cabname);
	public void nobookings();
	public void showCustomers(int id,String fname,String email,String pass,String mobno);
}
