package com.image.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class TestingWIthUpdate {
		public static void main(String[] args) throws SQLException {
			Scanner sc = new Scanner(System.in);
			
			Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
			
			//boolean retval = stmt.execute(null); //use for stored procedure
			//int noOfRowAffected = stmt.executeUpdate();//use for simple insert update and delete statement
			//ResultSet rs = stmt.executeQuery("select * from employee"); //for selecting the data
			
			//delete the data with spl id
			System.out.println("your id : ");
			int id = sc.nextInt();
			sc.nextLine();

			String query = "update employee set name = ? pricne where id = ?";
			PreparedStatement stmt = con.prepareStatement(query);
			int row = stmt.executeUpdate(query);
			if(row>0) {
				System.out.println("updated successfully");
			}
			else {
				System.out.println("record in not inserted");
			}
			
		}
	}
