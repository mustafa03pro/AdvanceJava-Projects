package com.mustafa.Aug20.insertJDBC;

import java.io.ObjectInputStream.GetField;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

class Employee{
	int id;
	String name;
	int age;
	double salary;
	//ArrayList<Employee> list;
	public Employee(int id, String name, int age, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.age = age;
		this.salary = salary;
		//list=new ArrayList<Employee>();
	}
	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + ", age=" + age + ", salary=" + salary + "]";
	}
	
	
	
	

}

public class EmployeeDemo {

	public static void main(String[] args) throws Exception {
		Class.forName("oracle.jdbc.driver.OracleDriver");
		Connection con=DriverManager.getConnection("jdbc:oracle:thin:@localhost:1521:ORCL","advmustafa","mustafa");
		Statement stmt=con.createStatement();
		ArrayList<Employee> list=new ArrayList<Employee>();
		ResultSet rs= stmt.executeQuery("select * from Employe where age>25");
		//Employee e1=new Employee(0, null, 0, 0);
		
		
		
		
		while(rs.next()) {
			list.add(new Employee(rs.getInt(1), rs.getString(2), rs.getInt(3), rs.getDouble(4)));
			
			
					
					
			
		}
		list.forEach(System.out::println);
		
		
		
		
		

	}

}
