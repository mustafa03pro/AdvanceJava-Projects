package com.mustafa.Aug19.tableTask;


import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class CatalogSystem {

	public static void main(String[] args)  {
	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		System.out.println("statement created");
		
		String productTable=
				"""
				create table Product1(
				product_id number(4) primary key,
				product_name varchar2(10) ,
				 price number(7,2),
				  stock number(13)
				  )
				""";
		String customerTable=
				"""
				create table Customer(
				customer_id number(4) primary key,
				 name varchar(2) not null,
				  email varchar2(10),
				   phone number(10)
				)
				
				""";
		String orderTable=
				"""
				create table Order1(
				order_id number(4),
				 customer_id number(4) references Product(product_id),
				  order_date date,
				   total_amount number(8,2)
				
				)
				""";
		//stmt.execute(productTable);
		System.out.println("product table created");
		//stmt.execute(customerTable);
		System.out.println("customer table created");
		stmt.execute(orderTable);
		System.out.println("order table created");

		

	}catch(Exception e)
	{
		e.printStackTrace();
	}

}
}
