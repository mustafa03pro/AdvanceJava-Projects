package com.mustafa.aug25.studentregistration;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

//import com.mustafa.Aug20.insertJDBC.Employee;

public class StudentDataFunctionality {
	
	public static boolean addStudentToDataBase(Student s) {
		Connection con=ConnectionProvider.getConn();
		//String insertQuery="insert into student101 values(?,?,?,?)";
		boolean ans=false;
		try {
			//boolean ans=false;
			String insertQuery=
					"""
					insert into student101 values (?, ?, ?, ?)
					""";
			
			
			
			PreparedStatement pstmt=con.prepareStatement(insertQuery);
			pstmt.setString(1, s.getName());
			pstmt.setInt(2, s.getId());
			pstmt.setString(3, s.getAddress());
			pstmt.setString(4, s.getAdharNo());
			
			int res=pstmt.executeUpdate();
			if(res>=1) {
				System.out.println("data added");
				ans=true;
			}
			else {
				System.out.println("data not added");
			}
			
	       
			
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		 return ans;
		
		
	}
	public static List<Student> displayStudentData(){
		Connection con=ConnectionProvider.getConn();
		PreparedStatement pstmt;
		ArrayList<Student> list=new ArrayList<Student>();
		try {
			pstmt = con.prepareStatement("select * from student101");
			
			ResultSet rs=pstmt.executeQuery();
			while(rs.next()) {
				list.add(new Student(rs.getString(1), rs.getInt(2), rs.getString(3), rs.getNString(4)));
			}
			 list.forEach(System.out::println);
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return list;
		 
	}
	public static int updateStudentData(String name) {
		
		Connection con=ConnectionProvider.getConn();
		Scanner sc=new Scanner(System.in);
		
		try {
			String updateQuery=
					"""
					update  student101 set  ADDRESS =?, ADHARNO=? where name=? 
					
					""";
			PreparedStatement pstmt=con.prepareStatement(updateQuery);
			
			System.out.println("enter the new addres ");
			String naddres=sc.nextLine();
			System.out.println("enter the new adhar no ");
			String nadher=sc.nextLine();
			
			pstmt.setString(1, naddres);
			pstmt.setString(2, nadher);
			pstmt.setString(3, name);
			int k=pstmt.executeUpdate();
			if(k>=1) {
				System.out.println("data updated sucessfully");
				return 1;
				
			}
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
		
	}
	public static int deleteStudentData(int id) {
		Connection con=ConnectionProvider.getConn();
		Scanner sc=new Scanner(System.in);
		
		try {
			String deleteQuery=
					"""
					delete from student101 where id=?
					
					""";
			PreparedStatement pstmt=con.prepareStatement(deleteQuery);
			
			
			
			pstmt.setInt(1, id);
			int k=pstmt.executeUpdate();
			if(k>=1) {
				System.out.println("data deleted sucessfully");
				return 1;
				
			}
			
			
			
			
			
			
			
			
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return 0;
		
		
	}

}
