package com.jdbc;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBCEx {

	public static void main(String[] args) throws SQLException {
	
//          try {
//        	  //loading the driver
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			
//			//establish the connection
//			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch71","root","root");
//		 
//          
//           //statement creation
//			Statement st=con.createStatement();
//			
//		   // execute
//			int n=st.executeUpdate("insert into student(stname,marks)values('abcd',100)");
//            if(n>0) {
//            	System.out.println(n+"rows effected");
//            	
//            }else {
//            	System.out.println("somethinh went wrong");
//            }
//          
//          } catch (ClassNotFoundException e) {
//			
//			e.printStackTrace();
//		  }
//		-----------------------------------prepared statement with select----------------------
//		try {
//			Class.forName("com.mysql.cj.jdbc.Driver");
//			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch71","root","root");
//			PreparedStatement ps=con.prepareStatement("select * from student where stno=? and stname=?");
//			ps.setInt(1,1);
//			ps.setString(2, "abcd");
//			ResultSet rs =ps.executeQuery();
//             while(rs.next()) {
//            	 System.out.println(rs.getInt(1) + ":" + rs.getString(2) + ":" + rs.getInt(3));
//
//             }
//        
//        } catch (ClassNotFoundException e) {
//			
//			e.printStackTrace();
//		  }
		
		
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			Connection con=DriverManager.getConnection("jdbc:mysql://localhost:3306/batch71","root","root");
			PreparedStatement ps=con.prepareStatement("insert into student (stno,stname) values(?,?),(?,?),(?,?)");
			ps.setInt(1,6);
			ps.setString(2, "sai");
			ps.setInt(3, 7);
			ps.setString(4, "swathi");
			ps.setInt(5, 8);
			ps.setString(6, "sahithi");
			int n =ps.executeUpdate();
		   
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
        catch (SQLException  e) {
			
			e.printStackTrace();
		  }
	
	}
	


}
