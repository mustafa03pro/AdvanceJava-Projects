package com.mustafa.Aug24.preparedStatement;

import java.io.FileInputStream;
import java.io.FileReader;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Properties;
import java.util.Scanner;

public class PreparedStaementDemo1 {

	public static void main(String[] args)  {
		try {
			Properties props=new Properties();
			props.load(new FileReader("connection-info.properties"));
			String url=props.getProperty("url");
			String usn=props.getProperty("usn");
			String pwd=props.getProperty("pwd");
			String inserQuery=
					"""
					Insert into course1(course_id,course_name,course_fee)
					values(course_seq1.nextval,?,?)
					
					""";
			try(Connection con=DriverManager.getConnection(url,usn,pwd);
					PreparedStatement pstmt=con.prepareStatement(inserQuery);
					
					){
				Scanner sc=new Scanner(System.in);
				String option="N";
				do {
				System.out.print("\nenter the coure name");
				String courseName=sc.nextLine();
				System.out.print("\nenter the couse fee");
				double fee=sc.nextDouble();
				pstmt.setString(1, courseName);
				pstmt.setDouble(2, fee);
				int numberofRow=pstmt.executeUpdate();
				System.out.println("\n"+numberofRow+"row inserted");
				System.out.println("do yoty want to continue (Y/N)");
				option=sc.next();sc.nextLine();
				
				
				
			}while(option.equalsIgnoreCase("Y"));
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
