package com.image.resultSetandrowSet;

import java.sql.SQLException;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

public class RowSetForInsert {
	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		
		JdbcRowSet rowSet = RowSetProvider.newFactory().createJdbcRowSet();
		rowSet.setUrl(url);
		rowSet.setUsername(username);
		rowSet.setPassword(password);
		
		rowSet.setCommand("select * from employee");
		rowSet.execute();
		
		while(rowSet.next()) {
			//Generating cursor Moved event
			System.out.println("Id : " + rowSet.getInt(1));
			System.out.println("Name : " + rowSet.getString(2));
			System.out.println("Department : " + rowSet.getString(3));
			System.out.println("Salary : " + rowSet.getDouble(4));
			
		}
		
		//rowSet.last();
		rowSet.first();
		
		//insert new row
		rowSet.moveToInsertRow();
		rowSet.updateInt(1, 203);
		rowSet.updateString(2, "Diya");
		rowSet.updateString(3, "hr");
		rowSet.updateDouble(4, 44000);
		rowSet.insertRow();
	}
}
