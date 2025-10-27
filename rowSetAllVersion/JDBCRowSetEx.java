package com.image.rowSetAllVersion;

import java.sql.SQLException;
import javax.sql.rowset.JdbcRowSet;
import javax.sql.rowset.RowSetProvider;

public class JDBCRowSetEx {
	
	//Jdbc rowset is a connected rowset same as resultSet but it provide the extra fuctionality like event handling and java beans
	public static void setJDBCRowSet() {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		JdbcRowSet rs;
		
		try {
			rs = RowSetProvider.newFactory().createJdbcRowSet();
			rs.setUrl(url);
			rs.setUsername(username);
			rs.setPassword(password);
			rs.setCommand("select * from employee");
			rs.execute();
			
			
			
			System.out.println("------------Before updation--------------------");
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " : " + rs.getString(2) + " : " + rs.getString(3) + " : " + rs.getDouble(4));
			}
			
			
			//now perform updation on employee row 5th live
			rs.absolute(5); // move on 5th row
			rs.updateString("name", "rajan");
			rs.updateDouble("salary", 9000);
			rs.updateRow();  //update the row 5 with new column values
			//no need to acceptChange() because jdbc row connected to db everytime
			
			
			rs.beforeFirst();
			System.out.println("-----------After updation-----------------------");
			while(rs.next()) {
				System.out.println(rs.getInt(1) + " : " + rs.getString(2) + " : " + rs.getString(3) + " : " + rs.getDouble(4));
			}
			
			rs.close(); //This closes the rowset 
			
			//This will not work because rowset closed and nothing in rowset
//			rs.absolute(2); // move on 5th row
//			rs.updateString("name", "BOb");
//			rs.updateDouble("salary", 9000);
//			rs.updateRow();  //update the row 5 with new column values
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		}
	}

	public static void main(String[] args) {
		setJDBCRowSet();
	}
}
