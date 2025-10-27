package com.image.commitandsavepoint;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;

public class UsingSavepoint {

	public static void main(String[] args) throws SQLException {
		Connection con = null;
		Savepoint sp = null;
		
		try {
		con  = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
		//remove autocommit by false
		con.setAutoCommit(false);  //remove auto commit

//		statement - 1
		String query1 = "insert into employee (name, departement, salary) values(?,?,?);";
		PreparedStatement stmt = con.prepareStatement(query1);
		stmt.setString(1, "WWWWWW");
		stmt.setString(2, "tesi5inqgw");
		stmt.setDouble(3, 25000);
		stmt.executeUpdate();

		sp = con.setSavepoint();   //execute the statement till this statement even if exception occur after this
			
//		statement - 2
		String query2= "Update employee set name = ? where id = ?";
		PreparedStatement stmt2 = con.prepareStatement(query2);  
		stmt2.setString(1, "Harish Kumar");
		stmt2.setInt(2, 113);		
		int rows = stmt2.executeUpdate();  //not get value because syntax error
		
//		delete statement - 3
		String deleteQuery = "Delete from employee where id = ?";
		PreparedStatement pst = con.prepareStatement(deleteQuery);
		pst.setInt(1, 102);
		
		if (pst.executeUpdate() > 0) {
			System.out.println("Deletion Done.!");
		}
		Savepoint deleteSavePoint = con.setSavepoint();           // ************ Save-point
		
		
		if(rows > 0) {
			System.out.println("Updated");
		}
		}catch(Exception e){
			e.printStackTrace();
		}
		finally {
	//	con.releaseSavepoint(sp);
			//con.rollback(sp);
			con.commit();
		}
		
		//yha mene dekha h ki pehla statement sahi chala and dusara exception de rha h to pehla vale ne db me koi changenhi kiya
		//kyuki dusara sahi chlata to db me change hota
	}

}
