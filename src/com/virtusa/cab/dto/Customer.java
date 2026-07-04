package com.virtusa.cab.dto;

public class Customer {
	
	private int cid;
	private String fname;
	private String email;
	private String pwd;
	private String mobno;
	
	public Customer() {
		super();
	}

	public Customer(int cid, String fname, String email, String pwd, String mobno) {
		this.cid = cid;
		this.fname = fname;
		this.email = email;
		this.pwd = pwd;
		this.mobno = mobno;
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

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPwd() {
		return pwd;
	}

	public void setPwd(String pwd) {
		this.pwd = pwd;
	}

	public String getMobno() {
		return mobno;
	}

	public void setMobno(String mobno) {
		this.mobno = mobno;
	}

	@Override
	public String toString() {
		return "Customer [cid=" + cid + ", fname=" + fname + ", email=" + email + ", pwd=" + pwd + ", mobno=" + mobno
				+ "]";
	}
	
	
	
	
}
