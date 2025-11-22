package com.mustafa.aug25.studentregistration;

public class Student {
	private String name ; 
	private int id;    
	private String address;
	private String adharNo;
	public Student(String name, int id, String address, String adharNo) {
		super();
		this.name = name;
		this.id = id;
		this.address = address;
		this.adharNo = adharNo;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getAddress() {
		return address;
	}
	public void setAddress(String address) {
		this.address = address;
	}
	public String getAdharNo() {
		return adharNo;
	}
	public void setAdharNo(String adharNo) {
		this.adharNo = adharNo;
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", id=" + id + ", address=" + address + ", adharNo=" + adharNo + "]";
	}	
	


}
