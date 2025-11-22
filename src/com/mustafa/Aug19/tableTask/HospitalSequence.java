package com.mustafa.Aug19.tableTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class HospitalSequence {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		System.out.println("connection completed");
		String doctorTableseq=
				"""
				create sequence Doctor_seq
				start with 1
				increment by 1
				
				""";
		String patienTableseq=
				"""
				create sequence Paitent_seq
				start with 1
				increment by 1
				
				""";
		String appointmentTableseq=
				"""
				create sequence appointment_seq
				start with 1
				increment by 1
				
				""";
		stmt.execute(doctorTableseq);
		System.out.println("doctor seq");
		stmt.execute(patienTableseq);
		System.out.println("paitent seq");
		stmt.execute(appointmentTableseq);
		System.out.println("appointment seq");


	}

}
