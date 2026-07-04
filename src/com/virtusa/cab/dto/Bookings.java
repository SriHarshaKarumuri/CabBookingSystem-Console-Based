package com.virtusa.cab.dto;

public class Bookings {
	
	private int bid;
	private int cid;
	private String fname;
	private String mobno;
	private String cab_id;
	private String cabname;
	private int did;
	private String pickup;
	private String drop;
	public Bookings() {
		super();
	}
	public Bookings(int bid, int cid, String fname, String mobno, String cab_id, String cabname, int did,String pickup,String drop) {
	
		this.bid = bid;
		this.cid = cid;
		this.fname = fname;
		this.mobno = mobno;
		this.cab_id = cab_id;
		this.cabname = cabname;
		this.did = did;
		this.pickup = pickup;
		this.drop = drop;
	}
	public int getBid() {
		return bid;
	}
	public void setBid(int bid) {
		this.bid = bid;
	}
	public int getCid() {
		return cid;
	}
	public void setCid(int cid) {
		this.cid = cid;
	}
	public String getFname() {
		return fname;
	}
	public void setFname(String fname) {
		this.fname = fname;
	}
	public String getMobno() {
		return mobno;
	}
	public void setMobno(String mobno) {
		this.mobno = mobno;
	}
	public String getCab_id() {
		return cab_id;
	}
	public void setCab_id(String cab_id) {
		this.cab_id = cab_id;
	}
	public String getCabname() {
		return cabname;
	}
	public void setCabname(String cabname) {
		this.cabname = cabname;
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	
	public String getPickup() {
		return pickup;
	}
	public void setPickup(String pickup) {
		this.pickup = pickup;
	}
	public String getDrop() {
		return drop;
	}
	public void setDrop(String drop) {
		this.drop = drop;
	}
	@Override
	public String toString() {
		return "Bookings [bid=" + bid + ", cid=" + cid + ", fname=" + fname + ", mobno=" + mobno + ", cab_id=" + cab_id
				+ ", cabname=" + cabname + ", did=" + did + ", pickup=" + pickup + ", drop=" + drop + "]";
	}
	
	
	
	
	

}
