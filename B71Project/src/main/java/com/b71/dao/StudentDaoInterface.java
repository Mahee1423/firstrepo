package com.b71.dao;

import com.b71.model.Login;
import com.b71.model.Student;

public interface StudentDaoInterface {
	public String insertStudent(Student s);
	public String selectByUsername(Login l);

}
