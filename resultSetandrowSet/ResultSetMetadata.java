package com.image.resultSetandrowSet;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.ResultSetMetaData;
import java.sql.Statement;

public class ResultSetMetadata {

	public static void main(String[] args) {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		
		try {
			Connection con = DriverManager.getConnection(url, username, password);
			System.out.println("Connection established");
			
			Statement st = con.createStatement();
			ResultSet rs = st.executeQuery("select * from employee");
			
			ResultSetMetaData md= rs.getMetaData();
			int columnCount = md.getColumnCount();
			
			
			for(int i = 1 ; i <= columnCount ; i++) {
				System.out.println(md.getColumnName(i) + " : "  + md.getColumnTypeName(i));
			}
			
			System.out.println("\n");
			
			
			String columnName = md.getColumnName(1);
			System.out.println("Column Name : " + columnName);
			String columnClassName = md.getColumnClassName(1);
			System.out.println("Column class Name : " + columnClassName);
			String columnLabel = md.getColumnLabel(1);
			System.out.println("Column lavel : " + columnLabel);
			int columnType = md.getColumnType(4);
			System.out.println("Column type : " + columnType);
		
			System.out.println(	md.getColumnTypeName(1));
			System.out.println(md.isAutoIncrement(1));
			System.out.println("\n"+md.getSchemaName(1));
			System.out.println(md.getTableName(1));
			System.out.println(md.getColumnDisplaySize(1));
			System.out.println(md.getCatalogName(1));

			con.close();
		}		catch(Exception e) {
			System.out.println(e.getMessage());
		}	
	}
}
