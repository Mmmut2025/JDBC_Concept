package com.image.dataconnectionsecondway;

import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.cj.jdbc.MysqlDataSource;

public class ConnectionWIthoutDriver {
	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		MysqlDataSource mysqlDS = null;
		
		try {
			mysqlDS = new MysqlDataSource();
			mysqlDS.setUrl(url);
			mysqlDS.setUser(username);
			mysqlDS.setPassword(password);
			
			Connection con = mysqlDS.getConnection();
			System.out.println("Connection established");
			Statement st = con.createStatement(
					ResultSet.TYPE_SCROLL_INSENSITIVE,
					ResultSet.CONCUR_READ_ONLY
					);
			
			
			ResultSet rs = st.executeQuery("select * from employee");
			rs.next();
			System.out.println(rs.getString(2));
			rs.next();
			System.out.println(rs.getString(2));
			rs.first();
			System.out.println(rs.getString(2));
			rs.next();
			System.out.println(rs.getString(2));
			rs.last();
			System.out.println(rs.getString(2));
			rs.absolute(8);
			System.out.println(rs.getString(2));
			rs.previous();
			System.out.println(rs.getString(2));
		
			
		}		catch(Exception e) {
			System.out.println(e.getMessage());
		}	
	}
}
