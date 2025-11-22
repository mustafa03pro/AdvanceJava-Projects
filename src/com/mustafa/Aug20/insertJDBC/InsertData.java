package com.mustafa.Aug20.insertJDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class InsertData {

	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
//		String employyrTable=
//				"""
//				create table Employe(
//				Id		     number(8),
//              name		     varchar2(20),
//               age		     number(3),
//              salary		     number(8,2)
//              )
//				
//				""";
//		stmt.execute(employyrTable);
//		System.out.println("table created");
//		String emplyeSeq=
//				"""
//				create sequence employe_seq
//				start with 1
//				increment by 1
//				
//				""";
//		stmt.execute(emplyeSeq);
//		System.out.println("sequance created");
//		stmt.executeUpdate(
//				"""
//				insert into Employe(id,name,age,salary)
//				values(employe_seq.nextval,'Naresh',22,23432.6)
//
//				""");
//		stmt.executeUpdate(
//				"""
//				insert into Employe(id,name,age,salary)
//				values(employe_seq.nextval,'Suresh',23,32222.5)
//				
//				""");
//		stmt.executeUpdate(
//				"""
//				insert into Employe(id,name,age,salary)
//				values(employe_seq.nextval,'Jain',32,43332.6)
//				
//				""");
//		stmt.executeUpdate(
//				"""
//				insert into Employe(id,name,age,salary)
//				values(employe_seq.nextval,'David',	27	,15009.2)
//				
//				""");
//		stmt.executeUpdate(
//				"""
//				insert into Employe(id,name,age,salary)
//				values(employe_seq.nextval,'Anthony',34,32322.5)
//				
//				""");
//		System.out.println("data inserted sucessfully");

	}

}
