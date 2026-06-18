package com.neobank360.dto;


public class UserProfileResponse {

    public String getFirstName() {
		return firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public String getPanNumber() {
		return panNumber;
	}

	public String getAadharNumber() {
		return aadharNumber;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	

	private String firstName;
    private String lastName;
    private String panNumber;
    private String aadharNumber;
    private String accountNumber;

    public UserProfileResponse(
        String firstName,
        String lastName,
        String panNumber,
        String aadharNumber,
        String accountNumber
    ) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.panNumber = panNumber;
        this.aadharNumber = aadharNumber;
        this.accountNumber = accountNumber;
    }
}
