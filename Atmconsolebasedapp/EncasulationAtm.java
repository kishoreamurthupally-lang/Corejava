package com.Atmconsolebasedapp;


public  class EncasulationAtm {
	
	

	private String accountNumber; 
	
	private String holdername;
	
	private String checkbalance;
	
	private String pinnumber;
	
	
	public EncasulationAtm(String accountNumber, String holdername, String checkbalance, String pinnumber) {
		super();
		this.accountNumber = accountNumber;
		this.holdername = holdername;
		this.checkbalance = checkbalance;
		this.pinnumber = pinnumber;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {
		this.accountNumber = accountNumber;
	}

	public String getHoldername() {
		return holdername;
	}

	public void setHoldername(String holdername) {
		this.holdername = holdername;
	}

	public String getCheckbalance() {
		return checkbalance;
	}

	public void setCheckbalance(String checkbalance) {
		this.checkbalance = checkbalance;
	}

	public String getPinnumber() {
		return pinnumber;
	}

	public void setPinnumber(String pinnumber) {
		this.pinnumber = pinnumber;
	}
	
	

}
