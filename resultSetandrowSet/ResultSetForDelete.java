package com.image.resultSetandrowSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultSetForDelete {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("Connection established");
			Statement st = con.createStatement(
					ResultSet.TYPE_SCROLL_INSENSITIVE,
					ResultSet.CONCUR_UPDATABLE
					);
			
			
			ResultSet rs = st.executeQuery("select * from employee");
			rs.next();
			System.out.println(rs.getString(2));
			
			rs.absolute(4); //move on 4th row
			System.out.println(rs.getString(2));
			
			rs.deleteRow();
			
			System.out.println(rs.getString(2));
			con.close();
			
		}		
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
}
