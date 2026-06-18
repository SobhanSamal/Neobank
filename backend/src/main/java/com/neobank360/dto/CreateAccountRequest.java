package com.neobank360.dto;

public class CreateAccountRequest {

    public String getDob() {
		return dob;
	}
	public String getGender() {
		return gender;
	}
	public String getAddress() {
		return address;
	}
	private String dob;
    private String gender;
    private String address;
}