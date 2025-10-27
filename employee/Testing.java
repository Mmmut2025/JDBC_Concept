package com.image.employee;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.Scanner;

public class Testing {
	
	//boolean retval = stmt.execute(null); //use for stored procedure
	//int noOfRowAffected = stmt.executeUpdate();//use for simple insert update and delete statement
	//ResultSet rs = stmt.executeQuery("select * from employee"); //for selecting the data
	

	public static void main(String[] args) throws SQLException {
		Scanner sc = new Scanner(System.in);
		
		Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
		System.out.println("please enter the id ");
		int id = sc.nextInt();
		
		//Statement stmt = con.createStatement();
		//ResultSet rs = stmt.executeQuery("select * from employee where id = " + id);
		
		PreparedStatement stmt = con.prepareStatement("select * from employee where id  = ?");
		stmt.setInt(1, id);
		ResultSet rs = stmt.executeQuery();

		
		if(rs.next()) {
			System.out.println(rs.getString(2));
		}
		else {
			System.out.println("NO record in databae with this id");
		}
	}
}
