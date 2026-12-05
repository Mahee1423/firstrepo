package com.oops;

// copy -- dont not copy objects it references
class Addres {
	String city;

	Addres(String city) {
		this.city = city;
	}

}

class Employe implements Cloneable {
	String name;
	Addres address;

	Employe(String name, Addres address) {
		this.name = name;
		this.address = address;
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		Employe emp = (Employe) super.clone();
		emp.address  = new Addres(emp.address.city);
		return emp;
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", address=" + address.city + "]";
	}

}

public class TestDeepCo {

	public static void main(String[] args) throws CloneNotSupportedException {
		Addres adr = new Addres("hyderabad");

		Employe emp1 = new Employe("subhan", adr);

        Employe emp2 = (Employe) emp1.clone();

		System.out.println(emp1);
		System.out.println(emp2);
		System.out.println("after chnaging emp2");

		emp1.address.city = "bang";
		System.out.println(emp1);
		System.out.println(emp2);
		emp2.address.city="chennai";
		System.out.println(emp1);
		System.out.println(emp2);
	}

}