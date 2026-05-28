package com.view;

import java.util.Scanner;

import com.service.BankingService;

public class BankingManagementSystem {

	public static void main(String[] args) {
		BankingService service=new BankingService();
		Scanner obj=new Scanner(System.in);
		int choice=0;
		while(true) {
			System.out.println("***************************************************");
			System.out.println("***************************************************");
			System.out.println("**************** welcome to ***********************");
			System.out.println("******** banking management system ****************");
			System.out.println("***********  1. create Customer *******************");
			System.out.println("***********  2. create Account ********************");
			System.out.println("***********  3. Deposit amount *******************");
			System.out.println("***********  4. withdraw amount *******************");
			System.out.println("***********  5. View balance    *******************");
			System.out.println("***********  6. view accounts *********************");
			System.out.println("***********  7. exit  *****************************");
			System.out.println("***************************************************");
			System.out.println("***************************************************");
			
			choice=obj.nextInt();
			switch (choice) {
			case 1:
				System.out.println("enter customer id:");
				String cus_id=obj.next();
				System.out.println("enter customer name");
				String cus_name=obj.next();
				service.createCustomer(cus_id,cus_name);
			case 2:
				System.out.println("enter customer id:");
				cus_id=obj.next();
				System.out.println("enter customer number");
				String acc_num=obj.next();
				System.out.println("enter account type");
				String acc_type=obj.next();
				System.out.println("enter balance");
				double balance=obj.nextDouble();
				service.createAccount(cus_id, acc_type,acc_num,balance);
			case 7:
				System.out.println("thanks for using bms");
				return;
			default :
				System.out.println("please enter valid choice");
			
			
			}
		}
		

	}

}
