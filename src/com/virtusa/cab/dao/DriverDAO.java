package com.virtusa.cab.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import com.virtusa.cab.dto.Drivers;
import com.virtusa.cab.presentation.Displayer;
import com.virtusa.cab.util.DBConnection;

public class DriverDAO {
	
	private DriverDAO() {
		
	}
	
	
	public static List<Drivers> validateLogin(String gmail,String pass) {
		try {
			List<Drivers> li = new ArrayList<>();
			Connection con = DBConnection.getConnection();
			String q1 = "select * from drivers where dname=? and pwd=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setString(1, gmail);
			ps.setString(2, pass);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				Drivers d = new Drivers(rs.getInt(1),rs.getString(2),rs.getString(3),
						rs.getString(4),rs.getString(5));
				li.add(d);
			}
			return li;
		}
		catch(Exception e) {
			e.getMessage();
		}
		return Collections.emptyList();
	}
	
	
	

	public static List<Integer> getDrivers(String status,String city) {
		try {
			List<Integer> li = new ArrayList<>();
			Connection con = DBConnection.getConnection();
			String q1 = "select did from drivers where dstatus=? and city=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setString(1, status);
			ps.setString(2, city);
			ResultSet rs = ps.executeQuery();
			while(rs.next()) {
				li.add(rs.getInt(1));
			}
			return li;
		}
		catch(Exception e) {
			e.getMessage();
		}
		return Collections.emptyList();
	}
	
	
	public static boolean registerDriver(Drivers d) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "insert into drivers (dname,dstatus,pwd) values (?,?,?)";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setString(1,d.getDname());
			ps.setString(2,d.getDstatus());
			ps.setString(3,d.getPwd());
			int st = ps.executeUpdate();
			if(st!=0)
				return true;
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		return false;
	}
	
	public static boolean viewBooking(int did) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from bookings where did=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setInt(1, did);
			ResultSet rs = ps.executeQuery();
			boolean t = false;
			while(rs.next()) {
				Displayer.bookings(rs.getInt(1),rs.getInt(2),rs.getString(3),rs.getString(4)
						,rs.getString(5),rs.getString(6),rs.getInt(7),rs.getString(8),rs.getString(9));
				t=true;
			}
			if(t)
				return true;
		}
		catch(Exception e) {
			e.getMessage();
		}
		return false;
	}


	public static boolean endTrip(int did) {
		try {
			Connection con = DBConnection.getConnection();
			String q1 = "select * from bookings where did=?";
			PreparedStatement ps = con.prepareStatement(q1);
			ps.setInt(1, did);
			ResultSet rs = ps.executeQuery();
			boolean t = false;
			if(rs.next()) {
				
				String q2 = "update taxi set cab_status='not booked' where cab_id=?";
				PreparedStatement ps2 = con.prepareStatement(q2);
				ps2.setString(1, rs.getString(5));
				int upd = ps2.executeUpdate();
				
				
				String q3 = "delete from bookings where did=?";
				PreparedStatement ps3 = con.prepareStatement(q3);
				ps3.setInt(1, did);
				int upd1 = ps3.executeUpdate();
				
				String q4 = "update drivers set dstatus='not booked' where did=?";
				PreparedStatement ps4 = con.prepareStatement(q4);
				ps4.setInt(1, did);
				int upd2 = ps4.executeUpdate();
				t=true;
			}
			if(t)
				return true;
		}
		catch(Exception e) {
			e.getMessage();
		}
		return false;
	}


	public static boolean updateInfo(String name, String passe,int did) {
		try {
			Connection con = DBConnection.getConnection();
			String q2 = "update drivers set dname=?,pwd=? where did=?";
			PreparedStatement ps2 = con.prepareStatement(q2);
			ps2.setString(1, name);
			ps2.setString(2, passe);
			ps2.setInt(3, did);
			int upd = ps2.executeUpdate();
			if(upd!=0)
				return true;
		}
		catch(Exception e) {
			e.getMessage();
		}
		return false;
	}
}
