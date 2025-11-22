package com.mustafa.Aug21.ResultSetMetaData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class ResultSetMeetaDataDemo1 {

	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		Scanner sc=new Scanner(System.in);
		System.out.println("select the choice from\n1:create tablen\n2:insert data\n3:login");
		int choice=Integer.parseInt(sc.nextLine());
		switch (choice) {
		case 1:
			
			stmt.executeUpdate("create table UserDetails(uName varchar2(20),pWord varchar2(10),fName varchar2(10),lName varchar2(10),mid varchar2(20),phno number(10))");
			System.out.println("table created sucessfully");
			
			break;

		case 2:
			System.out.println("enter the user name");
			String uname=sc.nextLine();
			System.out.println("enter the password");
			String pWord=sc.nextLine();
			System.out.println("enter the first name");
			String fName=sc.nextLine();
			System.out.println("enter the last name");
			String lName=sc.nextLine();
			System.out.println("enter the email name");
			String mid=sc.nextLine();
			System.out.println("enter the phone no");
			double phno=Double.parseDouble(sc.nextLine());
			int k=stmt.executeUpdate("insert into userdetails values"
			+"('"+uname+"','"+pWord+"','"+fName+"','"+lName+"','"+mid+"',"+phno+")");
					if(k>0) {
						System.out.println("data inserted sucessfully");
					}
					break;
		case 3:
			System.out.println("enter the user name");
			String usernmae=sc.nextLine();
			System.out.println("enter the password");
			String password=sc.nextLine();
			ResultSet rs=stmt.executeQuery("select * from userdetails where uName='"+usernmae+"'and pWord='"+password+"'");
			if(rs.next())
			{
			System.out.println("login Successfull\nWelcome user:"+rs.getString("uName"));	
			}
			else {
				System.out.println("Login Failed.....");
			}
			}

			

	}

}
