package com.mustafa.aug25.studentregistration;

import java.util.Scanner;

public class StudentDataOperation {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		while(true) {
			System.out.println("\u001B[31m"+"Press 1: Add Student\r\n"
					+ "Press 2: Delete Student\r\n"
					+ "Press 3: Update Student by Name\r\n"
					+ "Press 4: Display All Students\r\n"
					+ "Press 5: Exit");
			int choice=Integer.parseInt(sc.nextLine());
			switch(choice) {
			case 1:
				System.out.println("enter the name");
				String sname=sc.nextLine();
				System.out.println("enter the id");
				int id=Integer.parseInt(sc.nextLine());
				System.out.println("enter the addres");
				String addres=sc.nextLine();
				System.out.println("enter the addhar number");
				String adhar=sc.nextLine();
				Student s1=new Student(sname, id, addres, adhar);
				boolean result=StudentDataFunctionality.addStudentToDataBase(s1);
				if(result) {
					System.out.println("inserted");
				}
				else {
					System.out.println("not inserted");
				}
				
				break;
			case 2:
				StudentDataFunctionality.displayStudentData();
				
				break;
			case 3:
				System.out.println("enter the name");
				String sname2=sc.nextLine();
				StudentDataFunctionality.updateStudentData(sname2);
				break;
			case 4:
				
				System.out.println("enter the id");
				int id3=Integer.parseInt(sc.nextLine());
				StudentDataFunctionality.deleteStudentData(id3);
				break;
			case 5:
				System.out.println("thank you visit again");
				System.exit(0);
				break;
			}
		}

	}

}
