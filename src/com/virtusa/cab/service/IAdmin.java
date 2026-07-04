package com.virtusa.cab.service;

public interface IAdmin {
	public static boolean showCustomers() {
		return false;
	}
	public boolean deleteCustomer(int cid);
	public boolean showBookings();
	public boolean addCab(String cabid,String cabname,
			String cabstatus,String cabtype);
	public boolean showCabs();
	
}
