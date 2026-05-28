package com.model;

public class CurrentAccount extends Account{
	
	private static final double OVER_DRAFT_LIMIT= -5000.00;
	
	public CurrentAccount(String accountnumber, Customer customer, double balance) {
		super(accountnumber, customer, balance);
		
	}

	@Override
	public void withdraw(double amount) {
		if(getBalance()-amount>=OVER_DRAFT_LIMIT) {
			setBalance(getBalance()-amount);
		}
		else {
			System.out.println("over draft limit exceeded");
		}
	
		
	}

	

}
