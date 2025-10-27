package com.image.commitandsavepoint;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class RemoveAutoCommit {

	public static void main(String[] args) throws SQLException {
		Connection con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
		//remove autocommit by false
		con.setAutoCommit(false);  //remove auto commit
		
		

		String query1 = "insert into employee values(?,?,?,?);";
		PreparedStatement stmt = con.prepareStatement(query1);
		stmt.setInt(1, 113);
		stmt.setString(2, "Jayant");
		stmt.setString(3, "tesiing");
		stmt.setDouble(4, 25000);
		stmt.executeUpdate();
		//not update data
		
		
		String query2= "select * fro employee where id = ?;";
		PreparedStatement stmt2 = con.prepareStatement(query2);  
		stmt2.setInt(1, 113);
		ResultSet rs = stmt2.executeQuery();  //not get value because syntax error
		if(rs.next()) {
			System.out.println(rs.getString(2));
		}
		
		con.commit();
		
		
		//yha mene dekha h ki pehla statement sahi chala and dusara exception de rha h to pehla vale ne db me koi changenhi kiya
		//kyuki dusara sahi chlata to db me change hota
	}

}
