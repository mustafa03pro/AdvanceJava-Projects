package com.mustafa.Aug19.tableTask;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class SequenceCatlog {

	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		System.out.println("connection completed");
		StringBuilder productTableseq=new StringBuilder();
		productTableseq.append("create sequence Product_seq\n");
		productTableseq.append("start with 1\n");
		productTableseq.append("increment by 1\n");
		String customerTableSeq=
				"""
				create sequence Customer_Seq
				start with 1
				increment by 1
				
				""";
		String orderTableSeq=
				"""
				create sequence Order1_Seq
				start with 1
				increment by 1
				
				""";
		stmt.execute(productTableseq.toString());
		System.out.println("product sequence");
		stmt.execute(customerTableSeq);
		System.out.println("customer sequence");
		stmt.execute(orderTableSeq);
		System.out.println("oder seq");
		
		

	}

}
