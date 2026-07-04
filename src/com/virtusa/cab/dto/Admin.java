package com.virtusa.cab.dto;

public class Admin {
	
	private int adminid;
	private String email;
	private String uname;
	private String pwd;
	public Admin() {
		super();
	}
	public Admin(int adminid, String email, String uname, String pwd) {
	
		this.adminid = adminid;
		this.email = email;
		this.uname = uname;
		this.pwd = pwd;
	}
	public int getAdminid() {
		return adminid;
	}
	public void setAdminid(int adminid) {
		this.adminid = adminid;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getUname() {
		return uname;
	}
	public void setUname(String uname) {
		this.uname = uname;
	}
	public String getPwd() {
		return pwd;
	}
	public void setPwd(String pwd) {
		this.pwd = pwd;
	}
	@Override
	public String toString() {
		return "Admin [adminid=" + adminid + ", email=" + email + ", uname=" + uname + ", pwd=" + pwd + "]";
	}
	
	
	

}
