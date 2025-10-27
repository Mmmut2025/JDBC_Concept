package com.image.commitandsavepoint;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Savepoint;

public class SavepointUndo {

	

	public static void main(String[] args) throws SQLException {
		Connection con = null;
		PreparedStatement st;
		Savepoint sp1 = null;
		Savepoint sp2 = null;
		Savepoint sp3 = null;
		
		try {
			con = DriverManager.getConnection("jdbc:mysql://localhost:3306/mydb","root","root123");
			con.setAutoCommit(false);
			
			//statement - 1
			String query1 = "insert into employee (name,departement,salary) values(?,?,?)";
			st = con.prepareStatement(query1);
			st.setString(1, "ram");
			st.setString(2, "rar");
			st.setDouble(3, 34000);
			st.executeUpdate();
			sp1 = con.setSavepoint();
			
			
//			//statement - 2
			String query2 = "update employee set name = ? where id = ?";
			st = con.prepareStatement(query2);
			st.setString(1, "Ravi");
			st.setInt(2, 105);
			st.executeUpdate();
			sp2 = con.setSavepoint();			
		
//			//statement - 3
			String query3 = "delete from employee where id = ?";
			st = con.prepareStatement(query3);
			st.setInt(1, 198);
			st.executeUpdate();
			sp3 = con.setSavepoint();
			
			
			//statement  - 4 
			String query4 = "select * from employee where id = ?";
			st = con.prepareStatement(query4);
			st.setInt(1, 192);
			ResultSet  rs  = st.executeQuery();
			if(rs.next()) {
				System.out.println(rs.getString(2));
			}
			Savepoint sp4 = con.setSavepoint();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		finally {
			//con.rollback();
			con.rollback(sp2);
			con.commit();
			con.close();
		}
	}
}
