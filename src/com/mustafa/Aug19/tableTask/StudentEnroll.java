package com.mustafa.Aug19.tableTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class StudentEnroll {

	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		System.out.println("statement created");
		
		String studentTable=
				"""
				create table Student1(
				 number(4) primary key,
				product_name varchar2(10) unique not null,
				 email varchar2(20),
				  department varchar2(13)
				  )
				""";
		String coursesTable=
				"""
				create table Course(
				Course_id number(4) primary key,
				 Coursename varchar(2) not null,
				 credits number(5)
				)
				
				""";
		//ENROLLMENTS (enrollment_id, student_id, course_id, enrollment_date)

		String enrollTable=
				"""
				create table Enrolment(
				enrollment_id number(4) primary key,
				 student_id number(4)  ,
				 course_id number(4) ,
				  enrollment_date date
				  
				
				)
				""";
		//stmt.execute(studentTable);
		System.out.println("student table created");
		//stmt.execute(coursesTable);
		System.out.println("course table created");
		stmt.execute(enrollTable);
		System.out.println("enroll table created");
		

	}

}
