package com.mustafa.Aug29.TranctionControll;

import java.sql.SQLException;
import java.util.Scanner;

public class Account_Operation {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		
		while(true) {
			System.out.println("Press 1 → Perform deposit & withdraw operation (transactional).\r\n"
					+ "Press 2 → Insert new account details.\r\n"
					+ "Press 3 → View all account details.\r\n"
					+ "Press 4 → Exit application.");
			int choice=Integer.parseInt(sc.nextLine());
			switch(choice) {
			case 1:
				System.out.print("enter the accontno :");
				long accno=Long.parseLong(sc.nextLine());
				System.out.print("enter the name :");
				String name=sc.nextLine();
				System.out.print("enter the balance :");
				double balance=Double.parseDouble(sc.nextLine());
				Account a1=new Account(accno, name, balance);
				
				boolean result=AccountOperations.addAccountDetails(a1);
				 if(result) {
					System.out.println("inserted");
				}
				else {
					System.out.println("not inserted");
				}
				 break;
			case 2:
				AccountOperations.viewAccountDetails();
				break;
			case 3:
				System.out.print("enter the accontno :");
				long accno1=Long.parseLong(sc.nextLine());
				System.out.print("enter the name :");
				String name1=sc.nextLine();
				System.out.print("enter the balance :");
				double balance1=Double.parseDouble(sc.nextLine());
				Account a2=new Account(accno1, name1, balance1);
				
				AccountOperations.transactionOperation(a2);
				break;
				
			case 4:
				System.out.println("==========Thank you visit again==================");
				System.exit(0);
				//break;
				
			
			}

		}
	}

}
