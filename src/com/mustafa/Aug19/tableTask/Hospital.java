package com.mustafa.Aug19.tableTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class Hospital {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		System.out.println("statement created");
		
		String doctorTable=
				"""
				
				create table Doctor(
				 doctor_id number(4) primary key,
				doctor_name varchar2(10) unique not null,
				 specialization varchar2(20),
				  salary number(8,2)
				  )
				""";
		String patientTable=
				"""
				
				create table Patient(
				patient_id number(4) primary key,
				 Coursename varchar(2) not null,
				 disease varchar(2) not null,
				 admitted_date date
				)
				
				""";
		//ENROLLMENTS (enrollment_id, student_id, course_id, enrollment_date)

		String appointmentTable=
				"""
				
				create table Appointement(
				appointment_id number(4) primary key,
				 doctor_id number(4)  references Doctor(doctor_id),
				 patient_id number(4) references Patient(patient_id),
				  appointment_date date
				  
				
				)
				""";
		//stmt.execute(doctorTable);
		System.out.println("doctor table created");
		//stmt.execute(patientTable);
		System.out.println("patient table created");
		stmt.execute(appointmentTable);
		System.out.println("appointment table created");
		


	}

}
