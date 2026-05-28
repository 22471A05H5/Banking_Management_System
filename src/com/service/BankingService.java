package com.service;

import java.beans.Customizer;
import java.util.LinkedHashMap;

import com.model.Account;
import com.model.CurrentAccount;
import com.model.Customer;
import com.model.SavingsAccount;

public class BankingService {
	
	private LinkedHashMap<String, Customer> customers;
	private LinkedHashMap<String, Account> accounts;
	
	public BankingService() {
		customers=new LinkedHashMap<String, Customer>();
		accounts=new LinkedHashMap<String, Account>();
	}

	public void createCustomer(String cus_id, String cus_name) {
		if(customers.containsKey(cus_id)) {
			System.out.println("customer id already exitss");
		}
		else {
			Customer obj=new Customer(cus_id, cus_name);
			customers.put(cus_id, obj);
			System.out.println("customer created successfully");
		}
		
		
	}

	public void createAccount(String cus_id, String acc_type, String acc_num, double balance) {
		if(customers.containsKey(cus_id)) {
			if(accounts.containsKey(acc_num)) {
				System.out.println("account number already exist...");
			}else {
				Account account;
			    Customer obj=customers.get(cus_id);
				
				if(acc_type.equalsIgnoreCase("Savings")) {
					account=new SavingsAccount(acc_num, obj, balance);
					accounts.put(acc_num, account);
					System.out.println("Savings account created");
				}else if(acc_type.equalsIgnoreCase("Current")) {
					account=new CurrentAccount(acc_num, obj, balance);
					accounts.put(acc_num, account);
					System.out.println("current account created");
				}else {
					System.out.println("Invalid account type.......");
				}
			}
			
		}
		else {
			System.out.println("customer id not exist");
		}
		
	}

	

}
