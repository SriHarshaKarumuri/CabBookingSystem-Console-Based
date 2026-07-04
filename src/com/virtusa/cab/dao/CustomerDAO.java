package com.virtusa.cab.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dto.Customer;
import com.virtusa.cab.presentation.CustomerCreate;
import com.virtusa.cab.presentation.Displayer;
import com.virtusa.cab.util.DBConnection;

public class CustomerDAO {
	private CustomerDAO() {
		
	}
	
	private static final Logger logger = LogManager.getLogger(CustomerDAO.class);
	
	public static String validateEmail(String email) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select fname from customers where email=?";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, email);
			ResultSet rs1 = ps1.executeQuery();
			if(rs1.next()) {
				return rs1.getString(1);
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return null;
	}
	
	
	public static List<Customer> validateLogin(String email, String pwd) {
		try {
			Connection con = DBConnection.getConnection();
			List<Customer> log = new ArrayList<>();
			String q1 = "select * from customers where pwd=? and email=?";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, pwd);
			ps1.setString(2, email);
			ResultSet rs2 = ps1.executeQuery();
				while(rs2.next()) {
				Customer c = new Customer(rs2.getInt(1),rs2.getString(2),rs2.getString(3)
						,rs2.getString(4),rs2.getString(5));
				log.add(c);
				}
					
			if(!log.isEmpty())
				return log;
			else
				return Collections.emptyList();
		}
		catch(Exception e){
			e.getStackTrace();
		}
		return Collections.emptyList();
	}
	
	public static boolean updateInfo(String name, String passe,int did) {
		try {
			Connection con = DBConnection.getConnection();
			String q2 = "update customers set fname=?,pwd=? where cid=?";
			PreparedStatement ps2 = con.prepareStatement(q2);
			ps2.setString(1, name);
			ps2.setString(2, passe);
			ps2.setInt(3, did);
			int upd = ps2.executeUpdate();
			if(upd!=0)
				return true;
		}
		catch(Exception e) {
			System.out.println(e);
			e.getMessage();
		}
		return false;
	}
	
	
	public static boolean availableCab(String type) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from taxi where cab_type=? and cab_status='not booked'";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, type);
			ResultSet rs1 = ps1.executeQuery();
			boolean status = false;
			while(rs1.next()) {
				Displayer.cabs(rs1.getString(1),rs1.getString(2),rs1.getString(3),
						rs1.getString(4));
				status=true;
			}
			if(status)
				return true;
		}
		catch(Exception e) {
	
			e.getStackTrace();
		}
	
		return false;
	}
	
	
	public static boolean bookCab(String cabid,int cid,String fname,String mobno,int did,String pickup,String drop) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from taxi where cab_id=?";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, cabid);
			ResultSet rs1 = ps1.executeQuery();
			if(rs1.next()) {
				String q2="update taxi set cab_status='booked' where cab_id=?";
				PreparedStatement ps2 = con.prepareStatement(q2);
				ps2.setString(1, cabid);
				int upd = ps2.executeUpdate();
				if(upd!=0) {
					String q3="insert into bookings (cid,fname,mobno,cab_id,cabname,did,pickup,droploc) values"
							+ "(?,?,?,?,?,?,?,?)";
					PreparedStatement ps3 = con.prepareStatement(q3);
					ps3.setInt(1, cid);
					ps3.setString(2, fname);
					ps3.setString(3, mobno);
					ps3.setString(4, cabid);
					ps3.setString(5, rs1.getString(2));
					ps3.setInt(6, did);
					ps3.setString(7, pickup);
					ps3.setString(8, drop);
					int ins = ps3.executeUpdate();
					String q4="update drivers set dstatus='booked' where did=?";
					PreparedStatement ps4 = con.prepareStatement(q4);
					ps4.setInt(1, did);
					int ins1 = ps4.executeUpdate();
					
					if(ins!=0 && ins1!=0)
						return true;
				}
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return false;
		
	}
	
	
	
	
	public static boolean register(String name,String email,String pass,String mobno) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "insert into customers (fname,email,pwd,mobno) values (?,?,?,?)";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, name);
			ps1.setString(2, email);
			ps1.setString(3, pass);
			ps1.setString(4, mobno);
			int reg = ps1.executeUpdate();
			if(reg!=0)
				return true;
		}
		catch(Exception e) {
			e.getStackTrace();
		}
		return false;
	}
	
	
	
	
	
	
	public static boolean showBookings(int cid) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from bookings where cid=?";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setInt(1, cid);
			ResultSet rs1 = ps1.executeQuery();
			boolean show = false;
			while(rs1.next()) {
				Displayer.bookings(rs1.getInt(1),rs1.getInt(2),rs1.getString(3)
						,rs1.getString(4),rs1.getString(5),rs1.getString(6),rs1.getInt(7),rs1.getString(8),rs1.getString(9));
				show=true;				
			}
			if(show)
				return true;
		}
		catch(Exception e) {
			e.getStackTrace();
		}
		return false;
	}
	
	
	
	
	public static boolean cancelBooking(int bid) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select cab_id from bookings where bid=?";
			String q = "select did from bookings where bid=?";
			String q2 = "delete from bookings where bid=?";
			String q3 = "update taxi set cab_status='not booked' where cab_id=?";
			String q4 = "update drivers set dstatus='not booked' where did=?";
			int did=0;
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setInt(1, bid);
			String cabid="";
			
			ResultSet rs1 = ps1.executeQuery();
			if(rs1.next()) {
				cabid = rs1.getString(1);
			}
			else
			{
				logger.info("No booking id");
				return false;
			}
			
			PreparedStatement ps = con.prepareStatement(q);
			ps.setInt(1, bid);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				did = rs.getInt(1);
			}
			else
			{
				logger.info("No Driver id");
				return false;
			}
		
			PreparedStatement ps2 = con.prepareStatement(q2);
			ps2.setInt(1, bid);
			int del = ps2.executeUpdate();
			
			PreparedStatement ps3 = con.prepareStatement(q3);
			ps3.setString(1, cabid);
			int upd = ps3.executeUpdate();
			
			PreparedStatement ps4 = con.prepareStatement(q4);
			ps4.setInt(1, did);
			int upd1 = ps4.executeUpdate();
			
			if(del!=0 && upd!=0 && upd1!=0) 
				return true;
			
		}
		catch(Exception e) {
			e.getStackTrace();
		}
		
		return false;
	}
	
	public static int count(int cid) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select count(bid) from bookings as b where b.cid=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setInt(1, cid);
			ResultSet rs1 = ps.executeQuery();
			int id = 0;
			while(rs1.next()) {
				id=rs1.getInt(1);
			}
			return id;
		}
		catch(Exception e) {
			e.getStackTrace();
		}
		return 0;
	}


	public static String checkCity(String state) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select city from location where city LIKE ?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setString(1, state+"%");
			ResultSet rs1 = ps.executeQuery();
			if(rs1.next()) {
				return rs1.getString(1);
			}
		}
		catch(Exception e) {
			e.getStackTrace();
		}
		return null;
	}
}
