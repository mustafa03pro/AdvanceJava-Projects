package com.mustafa.aug25.studentregistration;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionProvider {
	private static Connection con=null;
	private ConnectionProvider() {
		
	}
	public static Connection getConn()  {
		if(con==null) {
			String driverName="oracle.jdbc.driver.OracleDriver";
			String url="jdbc:oracle:thin:@localhost:1521:ORCL";
			String userName="advmustafa";
			String pwd="mustafa";
			try {
				Class.forName(driverName);
				con=DriverManager.getConnection(url,userName,pwd);
				
			}
			catch (Exception e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
//		Class.forName("oracle.jdbc.driver.OracleDriver");
//		 try {
//			con = DriverManager.getConnection("", "advmustafa", "");
//		} catch (Exception e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
		 return con;

	}

}
