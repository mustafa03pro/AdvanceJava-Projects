package com.mustafa.Aug19.tableTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SequnceStudent {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		System.out.println("connection completed");
		String studentTableseq=
				"""
				create sequence Student_seq
				start with 1
				increment by 1
				
				""";
		String CouseTableseq=
				"""
				create sequence Course_seq
				start with 1
				increment by 1
				
				""";
		String EnrilmentTableseq=
				"""
				create sequence enrolment_seq
				start with 1
				increment by 1
				
				""";
		stmt.execute(studentTableseq);
		System.out.println("student seq");
		stmt.execute(CouseTableseq);
		System.out.println("Course seq");
		stmt.execute(EnrilmentTableseq);
		System.out.println("enrolment seq");

	}

}
