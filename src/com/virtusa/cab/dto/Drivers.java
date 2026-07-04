package com.virtusa.cab.dto;

public class Drivers {
	
	private int did;
	private String dname;
	private String dstatus;
	private String pwd;
	private String city;
	public Drivers() {
		super();
	}
	public Drivers(int did, String dname, String dstatus, String pwd,String city) {
		
		this.did = did;
		this.dname = dname;
		this.dstatus = dstatus;
		this.pwd = pwd;
		this.city=city;
	}
	public int getDid() {
		return did;
	}
	public void setDid(int did) {
		this.did = did;
	}
	public String getDname() {
		return dname;
	}
	public void setDname(String dname) {
		this.dname = dname;
	}
	public String getDstatus() {
		return dstatus;
	}
	public void setDstatus(String dstatus) {
		this.dstatus = dstatus;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Drivers [did=" + did + ", dname=" + dname + ", dstatus=" + dstatus + ", pwd=" + pwd + ", city=" + city
				+ "]";
	}
	
	
	
}
