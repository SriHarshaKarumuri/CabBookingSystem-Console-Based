package com.virtusa.cab.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.virtusa.cab.dto.Drivers;
import com.virtusa.cab.presentation.CabMain;
import com.virtusa.cab.presentation.Displayer;
import com.virtusa.cab.util.DBConnection;

public class AdminDAO{
	
	private AdminDAO() {
		
	}
	
	public static final Logger logger = LogManager.getLogger(AdminDAO.class);
	
	public static boolean showCustomers() {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from customers";
			Statement ps1 = con.createStatement();
			ResultSet rs1 = ps1.executeQuery(q1);
			boolean status=false;
			while(rs1.next()) {
				Displayer.showCustomers(rs1.getInt(1), rs1.getString(2), rs1.getString(3),
						rs1.getString(4),rs1.getString(5));
				status=true;
			}
			if(status)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	
	public static boolean deleteCustomer(int cid) {
		try {

			Connection con = DBConnection.getConnection();
			String q1 = "select bid,cab_id,did from bookings where cid=?";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setInt(1, cid);
			ResultSet rs1 = ps1.executeQuery();
			while(rs1.next()) {
				
				String q2 = "delete from bookings where bid=?";
				String q3 = "update taxi set cab_status='not booked' where cab_id=?";
				String q4 = "update drivers set status='not booked where did=?";
				PreparedStatement ps2 = con.prepareStatement(q2);
				ps2.setInt(1, rs1.getInt(1));
				int del = ps2.executeUpdate();
				
				PreparedStatement ps3 = con.prepareStatement(q3);
				ps3.setString(1, rs1.getString(2));
				int upd = ps3.executeUpdate();
				
				PreparedStatement ps4 = con.prepareStatement(q4);
				ps3.setInt(1, rs1.getInt(3));
				int upd2 = ps4.executeUpdate();
				
				if(del==0 || upd==0 || upd2==0)
					return false;
			}
			String q4 = "delete from customers where cid=?";
			PreparedStatement ps2 = con.prepareStatement(q4);
			ps2.setInt(1, cid);
			int del = ps2.executeUpdate();
			if(del!=0)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	
	
	
	public static boolean showBookings() {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from bookings";
			Statement ps1 = con.createStatement();
			ResultSet rs1 = ps1.executeQuery(q1);
			boolean status=false;
			while(rs1.next()) {
				Displayer.bookings(rs1.getInt(1), rs1.getInt(2),rs1.getString(3),
						rs1.getString(4),rs1.getString(5),rs1.getString(6),rs1.getInt(7),rs1.getString(8),rs1.getString(9));
				status=true;
			}
			if(status)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	
	
	
	
	public static boolean addCab(String cabid,String cabname,String cabstatus,String cabtype) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "insert into taxi (cab_id,cabname,cab_status,cab_type) values (?,?,?,?)";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, cabid);
			ps1.setString(2, cabname);
			ps1.setString(3, cabstatus);
			ps1.setString(4, cabtype);
			int del = ps1.executeUpdate();
			if(del!=0)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	
	public static boolean showCabs() {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from taxi";
			Statement ps1 = con.createStatement();
			ResultSet rs1 = ps1.executeQuery(q1);
			boolean status=false;
			while(rs1.next()) {
				Displayer.cabs(rs1.getString(1), rs1.getString(2), rs1.getString(3),rs1.getString(4));
				status=true;
			}
			if(status)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	public static boolean delCabs(String cabid) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "delete from bookings where cab_id=?";
			PreparedStatement ps1 = con.prepareStatement(q1);
			ps1.setString(1, cabid);
			ps1.executeUpdate();
			String q2="delete from taxi where cab_id=?";
			PreparedStatement ps2 = con.prepareStatement(q2);
			ps2.setString(1, cabid);
			int st = ps2.executeUpdate();
			if(st!=0)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	public static boolean registerDriver(Drivers d) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "insert into drivers (dname,dstatus,pwd,city) values (?,?,?,?)";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setString(1,d.getDname());
			ps.setString(2,d.getDstatus());
			ps.setString(3,d.getPwd());
			ps.setString(4,d.getCity());
			int st = ps.executeUpdate();
			if(st!=0)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	public static List<Drivers> showAllDrivers(){
		try {
			List<Drivers> li =  new ArrayList<>();
			Connection con = DBConnection.getConnection();
			String q="select * from drivers";
			PreparedStatement ps = con.prepareStatement(q);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Drivers d = new Drivers(rs.getInt(1),rs.getString(2),rs.getString(3),rs.getString(4),rs.getString(5));
				li.add(d);
			}
			return li;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return Collections.emptyList();
	}
	
	public static List<String> showCity() {
		try {
			List<String> li = new ArrayList<>();
			Connection con = DBConnection.getConnection();
			String q="select * from location";
			PreparedStatement ps = con.prepareStatement(q);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				li.add(rs.getString(1));
			}
			return li;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return Collections.emptyList();
	}
	
	public static boolean addCity(String city) {
		try {
			Connection con = DBConnection.getConnection();
			String q="insert into location values (?)";
			PreparedStatement ps = con.prepareStatement(q);
			ps.setString(1, city);
			int st = ps.executeUpdate();
			if(st!=0)
				return true;
			
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
	public static boolean delCity(String city) {
		try {
			Connection con = DBConnection.getConnection();
			String q="delete from location where city LIKE ?";
			PreparedStatement ps = con.prepareStatement(q);
			ps.setString(1, city+"%");
			int st = ps.executeUpdate();
			if(st!=0)
				return true;
		}
		catch(Exception e) {
			System.out.println(e);
			logger.warn(e.getMessage());
		}
		return false;
	}

//	public static String validateEmail(String gmail) {
//		try {
//			System.out.println("IN DB "+gmail);
//			Connection con = DBConnection.getConnection();
//			String q1 = "select uname from admins where email=?";
//			PreparedStatement ps = con.prepareStatement(q1);
//			ps.setString(1, gmail);
//			ResultSet rs = ps.executeQuery();
//			if(rs.next()) {
//				return rs.getString(1);
//			}
//		}
//		catch(Exception e) {
//			logger.warn(e.getMessage());
//		}
//		return "";
//	}


	public static boolean validateLogin(String gmail,String pass) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select adminid from admins where email=? and pwd=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setString(1, gmail);
			ps.setString(2, pass);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				return true;
			}
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		
		return false;
	}


	public static boolean deleteDriver(int id) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from bookings where did=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				System.out.println(rs.getString(5));
				String q2 = "update taxi set cab_status='not booked' where cab_id=?";
				PreparedStatement ps2 = con.prepareStatement(q2);
				ps2.setString(1, rs.getString(5));
				int st = ps2.executeUpdate();
				
				String q3 = "delete from bookings where did=?";
				PreparedStatement ps3 = con.prepareStatement(q3);
				ps3.setInt(1, id);
				int st1 = ps3.executeUpdate();
				
				if(st==0 || st1==0)
					return false;
			}
			String q3 = "delete from drivers where did=?";
			PreparedStatement ps3 = con.prepareStatement(q3);
			ps3.setInt(1, id);
			int st1 = ps3.executeUpdate();
			if(st1!=0)
				return true;
		}
		catch(Exception e) {
			logger.warn(e.getMessage());
		}
		return false;
	}
	
}


