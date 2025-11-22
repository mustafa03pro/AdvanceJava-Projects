package com.mustafa.Aug21.ResultSetMetaData;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class DatabaseMetaData {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		ResultSet rs=stmt.executeQuery("select * from course");
	    ResultSetMetaData rsmd= rs.getMetaData();
	    java.sql.DatabaseMetaData dsam=con.getMetaData();
	    System.out.println(dsam.getDriverMinorVersion());
	    System.out.println(dsam.getDatabaseProductVersion());
	    System.out.println(dsam.getMaxColumnNameLength());
	    System.out.println(dsam.getDriverName());
	    System.out.println(dsam.getUserName());
	    System.out.println(dsam.getMaxUserNameLength());
	}

}
