package com.image.commitandsavepoint;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UsingAutoCommit {

	public static void main(String[] args) throws SQLException {
		Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
		
		//By default auto commit is availble in program

		String query1 = "insert into employee values(?,?,?,?);";
		PreparedStatement stmt = con.prepareStatement(query1);
		stmt.setInt(1, 111);
		stmt.setString(2, "hemant");
		stmt.setString(3, "Sales");
		stmt.setDouble(4, 14000);
		stmt.executeUpdate();
		//update data
		
		
		String query2= "select * fro employee where id = ?;";
		PreparedStatement stmt2 = con.prepareStatement(query2);  
		stmt2.setInt(1, 111);
		ResultSet rs = stmt2.executeQuery();  //not get value because syntax error
		if(rs.next()) {
			System.out.println(rs.getString(2));
		}
	}
}
