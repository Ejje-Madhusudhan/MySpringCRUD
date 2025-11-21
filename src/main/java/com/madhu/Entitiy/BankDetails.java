package com.madhu.Entitiy;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class BankDetails {
	
	
	private String bankName;
	private String accountentName;
	@Id
	private int accountNumber;
	private int ifsc;
	private String branch;
	private long contactNumber;
	public String getBankName() {
		return bankName;
	}
	public void setBankName(String bankName) {
		this.bankName = bankName;
	}
	public String getAccountentName() {
		return accountentName;
	}
	public void setAccountentName(String accountentName) {
		this.accountentName = accountentName;
	}
	public int getAccountNumber() {
		return accountNumber;
	}
	public void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	public int getIfsc() {
		return ifsc;
	}
	public void setIfsc(int ifsc) {
		this.ifsc = ifsc;
	}
	public String getBranch() {
		return branch;
	}
	public void setBranch(String branch) {
		this.branch = branch;
	}
	public long getContactNumber() {
		return contactNumber;
	}
	public void setContactNumber(long contactNumber) {
		this.contactNumber = contactNumber;
	}
	public BankDetails(String bankName, String accountentName, int accountNumber, int ifsc, String branch,
			long contactNumber) {
		super();
		this.bankName = bankName;
		this.accountentName = accountentName;
		this.accountNumber = accountNumber;
		this.ifsc = ifsc;
		this.branch = branch;
		this.contactNumber = contactNumber;
	}
	public BankDetails() {
		super();
		// TODO Auto-generated constructor stub
	}
      
	
}
