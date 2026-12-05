package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Update {

	public static void main(String[] args) throws SQLException {
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch71","root","root");
			PreparedStatement ps=con.prepareStatement("delete from student where stno=?");
			
			ps.setInt(1, 2);

			int n=ps.executeUpdate();
			
		   
             if(n>0) {
            	 
                 System.out.println(n+"rows effected");
             }
             else {
            	 System.out.println("something went wrong");
             }
             ps.close();
             con.close();
        
        } catch (ClassNotFoundException e) {
			
			e.printStackTrace();
		  }
	}

}
