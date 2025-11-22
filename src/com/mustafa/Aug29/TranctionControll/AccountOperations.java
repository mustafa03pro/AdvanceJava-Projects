package com.mustafa.Aug29.TranctionControll;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.util.Scanner;

public class AccountOperations {
	
	public static boolean addAccountDetails(Account account) {
		Connection con=Connectionclass.getConn();
		Scanner sc=new Scanner(System.in);
		boolean res=false;
		
		
		String insertQuery=
				"""
				insert into accounts (acc_no,acc_holder,balance)
				values(?,?,?)
				
				""";
		try {
			PreparedStatement pstmt=con.prepareStatement(insertQuery);
//			System.out.print("enter the accontno :");
//			long accno=Long.parseLong(sc.nextLine());
//			System.out.print("enter the name :");
//			String name=sc.nextLine();
//			System.out.print("enter the balance :");
//			double balance=Double.parseDouble(sc.nextLine());
			
			
			pstmt.setLong(1, account.getAccount_Number());
			pstmt.setString(2, account.getAccount_HolderName());
			pstmt.setDouble(3,account.getAccount_balance());
			int x=pstmt.executeUpdate();
			if(x>=1) {
				System.out.println("data added sucessfully");
				res=true;
			}
			else {
				System.err.println("data not added");
			}
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		
		return res;
		
	}
	public static void viewAccountDetails() {
	  Connection con=Connectionclass.getConn();
	  String select=
			  
			  """
	  		select * from accounts
	  		
	  		""";
	  try {
		PreparedStatement pstmt=con.prepareStatement(select);
		ResultSet rs=pstmt.executeQuery();
	     ResultSetMetaData rsmd=rs.getMetaData();
	     if(rs.next()) {
	    	 for(int i=0;i<=rsmd.getColumnCount();i++) {
	    		 System.out.println(rsmd.getColumnCount()+"\t\t");
		    	 
		    	 
		     }
	    	 System.out.println();
	    	 do {
	    		 System.out.println(rs.getString(1)+"\t\t"+rs.getString(2)+"\t\t"+rs.getString(3));
	    	 }
	    	 while(rs.next()) ;
	    		 
	    	 
	    	 
	     }
	     
		
		
		
	} catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	  
	  
	}
	public static void transactionOperation(Account account) throws SQLException  {
		Scanner sc=new Scanner(System.in);
		Connection con=Connectionclass.getConn();
		con.setAutoCommit(false);
		String updateQuery=
				"""
				update accounts set balance=balance+? where acc_no=?
				
				""";
		String updatewith=
				"""
				update accounts set balance=balance-? where acc_no=?
				
				""";
		
		try {
			{PreparedStatement pstmt=con.prepareStatement(updateQuery);
			System.out.print("enter the deposit balance: ");
			double upbalance=Double.parseDouble(sc.nextLine());
			System.out.print("enter the accno : ");
			long ance=Long.parseLong(sc.nextLine());
			
			
			
			pstmt.setDouble(1, upbalance);
			pstmt.setLong(2, ance);
			pstmt.addBatch();
			}
			{PreparedStatement pstmt=con.prepareStatement(updatewith);
			System.out.print("enter the withdraw balance: ");
			double withbalance=Double.parseDouble(sc.nextLine());
			System.out.print("enter the accno : ");
			long ance1=Long.parseLong(sc.nextLine());
			if(withbalance>account.getAccount_balance()) {
				System.err.println("insufficent balance");
			}
			else {
				pstmt.setDouble(1, withbalance);
				pstmt.setLong(2, ance1);
				pstmt.addBatch();
				con.setAutoCommit(true);
				pstmt.executeBatch();
				//System.out.println("\n"+numberofRow+"row inserted");
				System.out.println("updated sucessfuly");
				
			}
			
			
			
			
			
			}
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
	}


}
