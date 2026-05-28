package com.model;

public abstract class Account {
	private String accountnumber;
	private Customer customer;
	private double balance;
	
	public Account(String accountnumber, Customer customer, double balance) {
		super();
		this.accountnumber = accountnumber;
		this.customer = customer;
		this.balance = balance;
	}
	public String getAccountnumber() {
		return accountnumber;
	}
	public void setAccountnumber(String accountnumber) {
		this.accountnumber = accountnumber;
	}
	public Customer getCustomer() {
		return customer;
	}
	public void setCustomer(Customer customer) {
		this.customer = customer;
	}
	public double getBalance() {
		return balance;
	}
	public void setBalance(double balance) {
		this.balance = balance;
	}
	
	public void deposit(double amount) {
		balance+=amount;
		System.out.println("credited successfully");
	}
	public abstract void withdraw(double amount);
	
}
