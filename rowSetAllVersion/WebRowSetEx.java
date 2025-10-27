package com.image.rowSetAllVersion;

import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

import javax.sql.rowset.RowSetProvider;
import javax.sql.rowset.WebRowSet;

public class WebRowSetEx {
	
	static WebRowSet wrs;
	
	public static void main(String[] args) throws IOException {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		
		try {
			wrs = RowSetProvider.newFactory().createWebRowSet();
			wrs.setUrl(url);
			wrs.setUsername(username);
			wrs.setPassword(password);
			wrs.setCommand("select * from employee");
			wrs.execute(); //fetch data from db and store in memory
			
			System.out.println("before read xml----------");
			while(wrs.next()) {
				System.out.print(wrs.getInt(1) + " - ");
				System.out.print(wrs.getString(2) + " - ");
				System.out.print(wrs.getString(3) + " - ");
				System.out.print(wrs.getDouble(4) + " - ");
				System.out.println();
			}
			
			wrs.beforeFirst();
			readFromXML(); //read data from xml file
			
			
			System.out.println("after read xml----------");
			while(wrs.next()) {
				System.out.print(wrs.getInt(1) + " - ");
				System.out.print(wrs.getString(2) + " - ");
				System.out.print(wrs.getString(3) + " - ");
				System.out.print(wrs.getDouble(4) + " - ");
				System.out.println();
			}
			
			wrs.absolute(2); //move on 2nd row
			wrs.updateString("name", "Gautam");
			wrs.updateRow(); //UPDATE 2ND ROW
			
			Connection con = DriverManager.getConnection(url,username,password);
			con.setAutoCommit(false);
			wrs.acceptChanges(con);  //reconnect db again
			
			
			wrs.beforeFirst();
			System.out.println("change 2nd row and then sync back to db----------");
			while(wrs.next()) {
				System.out.print(wrs.getInt(1) + " - ");
				System.out.print(wrs.getString(2) + " - ");
				System.out.print(wrs.getString(3) + " - ");
				System.out.print(wrs.getDouble(4) + " - ");
				System.out.println();
			}
			
			
			//writeInXML(); //write data from memory to a local xml file
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}
	
	public static void writeInXML() throws IOException, SQLException {
		//for char data use filewriter and filereader
		//for binary data use fileinputstream and fileoutputstream
		
		FileWriter fr = new FileWriter("empdata.xml");
		wrs.writeXml(fr);
	}
	
	public static void readFromXML() throws IOException, SQLException {
		
		FileReader reader = new FileReader("empdata.xml");
		wrs.readXml(reader);
	}
}
