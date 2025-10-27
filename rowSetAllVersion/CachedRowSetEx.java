package com.image.rowSetAllVersion;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.CachedRowSet;


public class CachedRowSetEx {
	public static void setCachedRowSet() {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		CachedRowSet crs;
		
		try {
			//Step 1 : create the connection
			crs = RowSetProvider.newFactory().createCachedRowSet();
			crs.setUrl(url);
			crs.setUsername(username);
			crs.setPassword(password);
			crs.setCommand("select * from employee");
			crs.execute(); //load data from db to memory and disconnect
			//ab crs me data usi par kaam karenge
		
			//print data before updation  
			crs.beforeFirst();
			System.out.println("---before updation---");
			while(crs.next()) {
				System.out.println(crs.getString(2));
			}
		
			//update last row name, this will perform offline. no data connection right now
			crs.last();
			crs.updateString("name", "kumar");
			crs.updateRow(); //update last row's name in memory but not in db
			
			crs.beforeFirst();
			System.out.println("---After updation---");
			while(crs.next()) {
				System.out.println(crs.getString(2));
			}
			
			
			//To update last row's name in db call acceptchange(con2) with connection obj
			//we need to create connect with db again because my application disconnect to db right now
			Connection con12 = DriverManager.getConnection(url,username,password);
			con12.setAutoCommit(false);
			crs.acceptChanges(con12);  //means we want change rowset in given db
			//at the acceptChange() throw exeption -> autocommit already true
			//Because acceptchange() internally commit the change in db by calling con12.commit() 
			//but my application behaviour bydefault commit is true so it will throw exception
			//To solve this problem we need to do autocommit false at con12 connection 
			//by which con12 easily call commit later on using con12.commit()
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args){
		setCachedRowSet();
	}
}

