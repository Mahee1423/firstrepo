package com.collections;

public class Employee  implements Comparable<Employee>{

	String empname;
	int empId;
	int sal;
	
	Employee(){
		
	}
	
	public Employee(String empname, int empId, int sal) {
		super();
		this.empname = empname;
		this.empId = empId;
		this.sal = sal;
	}

	@Override
	public String toString() {
		return "Employee [empname=" + empname + ", empId=" + empId + ", sal=" + sal + "]";
	}

	@Override
	public int compareTo(Employee o) {
		if(this.sal<o.sal) {
			return +1;
		}
		else if(this.sal>o.sal) {
			return -1;
		}else
		return 0;
	}
}
