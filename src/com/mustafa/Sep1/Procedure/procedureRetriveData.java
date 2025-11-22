package com.mustafa.Sep1.Procedure;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Types;
import java.util.Scanner;

public class procedureRetriveData {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:orcl","advmustafa","mustafa");
		Scanner sc=new Scanner(System.in);
		CallableStatement cstmt=con.prepareCall("{call retrivestudentdata(?,?,?,?,?,?,?,?,?)}");
		System.out.println("enter the id");
		int id=Integer.parseInt(sc.nextLine());
		cstmt.setInt(1, id);
		cstmt.registerOutParameter(2,Types.NUMERIC );	
		cstmt.registerOutParameter(3,Types.VARCHAR );	
		cstmt.registerOutParameter(4,Types.VARCHAR );	
		cstmt.registerOutParameter(5,Types.VARCHAR );	
		cstmt.registerOutParameter(6,Types.VARCHAR );	
		cstmt.registerOutParameter(7,Types.NUMERIC );	
		cstmt.registerOutParameter(8,Types.VARCHAR );	
		cstmt.registerOutParameter(9,Types.NUMERIC );	
		cstmt.execute();
		System.out.println(cstmt.getInt(2));
		System.out.println(cstmt.getString(3));
		System.out.println(cstmt.getString(4));
		System.out.println(cstmt.getString(5));
		System.out.println(cstmt.getString(6));
		System.out.println(cstmt.getInt(7));
		System.out.println(cstmt.getString(8));
		System.out.println(cstmt.getInt(9));
		

	}

}
