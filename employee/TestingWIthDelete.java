package com.image.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class TestingWIthDelete {
		public static void main(String[] args) throws SQLException {
			Scanner sc = new Scanner(System.in);
			
			Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
			
			//delete the data spl row
			System.out.println("your id : ");
			int id = sc.nextInt();
			sc.nextLine();
			System.out.println("your name : ");
			String name = sc.nextLine();
			
			
//			Statement stmt = con.createStatement();
//			String query = "delete from employee where id = "+ id;
//			int row = stmt.executeUpdate(query);
			
			PreparedStatement stmt = con.prepareStatement("delete from employee where id = ? and name = ?");
			stmt.setInt(1, id);
			stmt.setString(2,name);
			int row = stmt.executeUpdate();
			
			if(row>0) {
				System.out.println("updated successfully");
			}
			else {
				System.out.println("record in not inserted");
			}
			
		}
	}
