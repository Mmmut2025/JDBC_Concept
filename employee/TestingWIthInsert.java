package com.image.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class TestingWIthInsert {
		public static void main(String[] args) throws SQLException {
			Scanner sc = new Scanner(System.in);
			
			Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");

			//insert the data
			System.out.println("please enter the yr detail");
			System.out.println("your name : ");
			String name = sc.nextLine();
			System.out.println("your id : ");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("your derpartment : ");
			String dep = sc.nextLine();
			System.out.println("your salary : ");
			double salary = sc.nextDouble();
			
//			Statement stmt = con.createStatement();
//			String query = "INSERT INTO employee VALUES (" + id + ", '" + name + "', '" + dep + "', " + salary + ");";
//			int row = stmt.executeUpdate(query);

			PreparedStatement stmt = con.prepareStatement("insert into employee values(?,?,?,?);");
			stmt.setInt(1, id);
			stmt.setString(2, name);
			stmt.setString(3, dep);
			stmt.setDouble(4, salary);
			int row = stmt.executeUpdate();
			
			if(row>0) {
				System.out.println("updated successfully");
			}
			else {
				System.out.println("record in not inserted");
			}
			
		}
	}
