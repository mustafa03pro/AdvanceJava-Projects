package com.mustafa.Aug28.Batch;

import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class batchUpdateDemo1 {

	public static void main(String[] args) throws Exception {
		try {
			Properties props=new Properties();
			props.load(new FileReader("connection-info.properties"));
			String url=props.getProperty("url");
			String usn=props.getProperty("usn");
			String pwd=props.getProperty("pwd");
			String inserQuery=
					"""
					Insert into employee_info(ID,NAME,DEPARTMENT,SALARY,EMAIL,DESIGNATION)
					values(employeeInfo.nextval,?,?,?,?,?)
					
					""";
			try(Connection con=DriverManager.getConnection(url,usn,pwd);
					PreparedStatement pstmt=con.prepareStatement(inserQuery);
					
					){
				Scanner sc=new Scanner(System.in);
				String option="N";
				do {
				System.out.print("enter the name : ");
				String Name=sc.nextLine();
				System.out.print("\nenter the department name");
				String department=sc.nextLine();
				System.out.print("\nenter the salary ");
				double salary=Double.parseDouble(sc.nextLine());
				
				System.out.print("\nenter the email ");
				String email=sc.nextLine();
				System.out.print("\nenter the designation name");
				String designation=sc.nextLine();
				pstmt.setString(1, Name);
				pstmt.setString(2, department);
				pstmt.setDouble(3, salary);
				pstmt.setString(4, email);
				pstmt.setString(5, designation);
				pstmt.addBatch();
				//System.out.println("\n"+numberofRow+"row inserted");
				System.out.println("do you want to continue (Y/N)");
				option=sc.next();sc.nextLine();
				
				
				
			}while(option.equalsIgnoreCase("Y"));
				int [] resultArray=pstmt.executeBatch();
				int numberOfRows=0;
				for(int value :resultArray) {
					numberOfRows+=value;
				}
				System.out.println(numberOfRows +"rows are inserted");
				System.out.println("\n +++++++++ thankyou visit again++++++++++++++++");
			}
				catch (SQLException e) {
					e.printStackTrace();
				}
					
		
		
		
		}
		
		
		catch(IOException e) {
			e.printStackTrace();
			
		}
	

	
	}

}
