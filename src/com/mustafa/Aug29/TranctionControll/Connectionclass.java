package com.mustafa.Aug29.TranctionControll;

import java.sql.Connection;
import java.sql.DriverManager;

public class Connectionclass {
	private static Connection con=null;
	public Connectionclass() {
		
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
		
		 return con;

	}
	

}
