package com.mustafa.Sep1.Procedure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Types;
import java.util.Scanner;

public class ProcedureDemo1 {

	public static void main(String[] args) throws Exception  {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","advmustafa","mustafa");
		Scanner sc=new Scanner(System.in);
		 
//		String Proceduresql=
//				"""
//				create or replace procedure 
//				InsertQuery(
//				stuId in number,stuRollNo in number,stuName in varchar2,stuBranch varchar2)
//				is 
//				begin
//				insert into studata values(stuId,stuRollNo,stuName,stuBranch);
//				end;
//				/
//				
//				
//				
//				""";
//		while(true) {
//			System.out.println("1=studata\n2=stuaddress\n3=stucontact");
//			int choice=Integer.parseInt(sc.nextLine());
//			switch(choice) {
//			case 1:
//				CallableStatement cstmt=con.prepareCall("{call InsertQuery(?, ?, ?, ?)}");
//				System.out.println("enter the sid:");
//				int id=Integer.parseInt(sc.nextLine());
//				System.out.println("enter the roll:");
//				int roll=Integer.parseInt(sc.nextLine());
//				System.out.println("enter the student name");
//				String name=sc.nextLine();
//				System.out.println("enter the branch name");
//				String branch=sc.nextLine();
//				cstmt.setInt(1, id);
//				cstmt.setInt(2, roll);
//				cstmt.setString(3, name);
//				cstmt.setString(4, branch);
//				cstmt.execute();
//				break;
//			case 2:
//				CallableStatement cstmt1=con.prepareCall("{call table2(?,?,?,?)}");
//				
//				System.out.println("enter the sid:");
//				int sid=Integer.parseInt(sc.nextLine());
//				System.out.println("enter the house no");
//				String house=sc.nextLine();
//				System.out.println("enter the ciyty");
//				String city=sc.nextLine();
//				System.out.println("enter the pin:");
//				int pin=Integer.parseInt(sc.nextLine());
//				cstmt1.setInt(1, sid);
//				cstmt1.setString(2, house);
//				cstmt1.setString(3, city);
//				cstmt1.setInt(4, pin);
//				cstmt1.execute();
//				break;
//			case 3:
//				CallableStatement cstmt2=con.prepareCall("{call table3(?,?,?)}");
//				System.out.print("enter the id");
//				int id2=Integer.parseInt(sc.nextLine());
//				System.out.print("enter the email");
//				String mail=sc.nextLine();
//				System.out.print("enter the phone no:");
//				int phone=Integer.parseInt(sc.nextLine());
//				cstmt2.setInt(1, id2);
//				cstmt2.setString(2, mail);
//				cstmt2.setInt(3, phone);
//				cstmt2.execute();
//				
//				
//				
//				
//			}
//			
//				
//			
//		}
		CallableStatement cstmt=con.prepareCall("{call studentdata(?,?,?,?,?,?,?,?,?)}");
		System.out.println("enter the sid:");
		int id=Integer.parseInt(sc.nextLine());
		System.out.println("enter the roll:");
		int roll=Integer.parseInt(sc.nextLine());
		System.out.println("enter the student name");
		String name=sc.nextLine();
		System.out.println("enter the branch name");
		String branch=sc.nextLine();
		System.out.println("enter the house no");
		String house=sc.nextLine();
		System.out.println("enter the ciyty");
		String city=sc.nextLine();
		System.out.println("enter the pin:");
		int pin=Integer.parseInt(sc.nextLine());
		
		System.out.print("enter the email");
		String mail=sc.nextLine();
		System.out.print("enter the phone no:");
		int phone=Integer.parseInt(sc.nextLine());
		
		
		cstmt.setInt(1, id);
		cstmt.setInt(2, roll);
		cstmt.setString(3, name);
		cstmt.setString(4, branch);
		
		cstmt.setString(5, house);
		cstmt.setString(6, city);
		cstmt.setInt(7, pin);
		cstmt.setString(8, mail);
		cstmt.setInt(9, phone);
		cstmt.execute();
		System.out.println("inserted");
			
		
				 
		
		
		
	}

}
