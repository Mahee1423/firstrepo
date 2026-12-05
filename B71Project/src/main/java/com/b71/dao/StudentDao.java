package com.b71.dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.b71.model.Login;
import com.b71.model.Student;
import com.utility.DBConnection;

public class StudentDao implements StudentDaoInterface{
      Connection con=null;
      String status="fail";
    		  @Override
	public String insertStudent(Student s) {
		try {
			 con=DBConnection.getConnection();
			 PreparedStatement ps=con.prepareStatement("insert into student values(?,?,?,?)");
			 ps.setString(1,s.getUsername());
			 ps.setString(2, s.getFirstname());
			 ps.setString(3, s.getLastname());
			 ps.setString(4, s.getPassword());
			 int n=ps.executeUpdate();
			 if(n>0) {
				 status="success";
				 System.out.println(n+"rows effceted");
			 }
		}
		catch(Exception e) {
			System.out.println(e);
		}
		return status;
	}
			  @Override
			  public String selectByUsername(Login l) {
				  int count=0;
				  try {
						 con=DBConnection.getConnection();
						 PreparedStatement ps=con.prepareStatement("select * from student where username=? and password=?");
						 ps.setString(1,l.getUsername());
						 
						 ps.setString(2, l.getPassword());
						 ResultSet rs=ps.executeQuery();
						while(rs.next()) {
							count++;	
						}
						if(count>0) {
							status="success";
						}
					}
					catch(Exception e) {
						System.out.println(e);
					}
				
				return status;
			  }

}
