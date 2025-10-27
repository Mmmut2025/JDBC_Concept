package com.image.resultSetandrowSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

public class ResultSetForInsert {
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
			
			rs.absolute(3); //move on 3th row
			
			//perform insertion operation in buffer last pos is 3rd
			rs.moveToInsertRow(); //create the row in buffer
			rs.updateInt(1, 114);        //insert data 
			rs.updateString(2,"chiya");
			rs.updateString(3, "dev");
			rs.updateDouble(4, 66000);
			rs.insertRow(); //insert row in db
			System.out.println(rs.getString(2)); //print 3rd row data
			rs.moveToCurrentRow(); //cursor back to 3rd row
			System.out.println(rs.getString(2)); //print 3rd row data
			con.close();
			
		}		
		catch(Exception e) {
			e.printStackTrace();
		}	
	}
}
