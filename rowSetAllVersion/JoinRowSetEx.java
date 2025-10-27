package com.image.rowSetAllVersion;

import java.sql.SQLException;

import javax.sql.rowset.CachedRowSet;
import javax.sql.rowset.JoinRowSet;
import javax.sql.rowset.RowSetProvider;

public class JoinRowSetEx {

	public static void main(String[] args) throws SQLException {
		String url = "jdbc:mysql://localhost:3306/mydb";
		String username = "root";
		String password = "root123";
		
		CachedRowSet  rowSet1 = RowSetProvider.newFactory().createCachedRowSet();
		rowSet1.setUrl(url);
		rowSet1.setUsername(username);
		rowSet1.setPassword(password);
		rowSet1.setCommand("select * from book");
		rowSet1.execute();
		
		CachedRowSet  rowSet2 = RowSetProvider.newFactory().createCachedRowSet();
		rowSet2.setUrl(url);
		rowSet2.setUsername(username);
		rowSet2.setPassword(password);
		rowSet2.setCommand("select * from author");
		rowSet2.execute();
		
		JoinRowSet jrs = RowSetProvider.newFactory().createJoinRowSet();
		jrs.addRowSet(rowSet1 , "auth_id");
		jrs.addRowSet(rowSet2 , "author_id");
		
		//jrs.execute();
		
		while(jrs.next()){
//			System.out.print(jrs.getInt(1) + " -> ");
//			System.out.print(jrs.getString(2) + " -> ");
//			System.out.print(jrs.getString(3) + " -> ");
//			System.out.print(jrs.getInt(4) + " -> ");
//			System.out.print(jrs.getString(5) + " -> ");	
//			System.out.println();
			
            System.out.println(jrs.getString("author_name") + " - " + jrs.getString("book_name"));


		}
		
	}
}
