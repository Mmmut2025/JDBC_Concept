package com.image.resultSetandrowSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultSetForUpdate {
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
			while(rs.next()) {
				System.out.println(rs.getString("name"));
			}
			rs.beforeFirst();
			rs.next();
			
			System.out.println("-----------------------------");
			
			
			
			//rs.absolute(8); //MOVE TO 5TH ROW
			//rs.first();
			rs.last();
			rs.updateString("name", "johny");
			rs.updateString("departement", "developer");
			rs.updateDouble("salary",50000);
			rs.updateRow();
			
			rs.beforeFirst();
			while(rs.next()) {
				System.out.println(rs.getString("name"));
			}
			
			con.close();
			
		}		
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
}



