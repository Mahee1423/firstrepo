package com.intro;

class A{
	A a;
}

public class Garbagecollector {
	@Override
	protected void finalize() throws Throwable {
		System.out.println("finalize method called");
		 }
		
	static void inside() {
		 Garbagecollector i=new Garbagecollector();
		 
	 }
	
	

	public static void main(String[] args) {
		System.out.println("main method started");
		 Garbagecollector g1=new  Garbagecollector();
		 A d=new A();
		 A s=new A();
		 d.a=s;
		 s.a=s;
		 d=null;
		 s=null;
		 System.out.println(d);
		 Garbagecollector g2=new  Garbagecollector();
		 Garbagecollector g3=new  Garbagecollector();
		 System.out.println(g1);
		 System.out.println(g2);
		 System.out.println(g3);
		 g1=null;
		 System.gc();
		 System.out.println(g1);
		 g1=g2;
		 System.out.println(g1);
		 System.out.println(g2);
		 new Garbagecollector();
		  g1.inside();
		 System.gc();
		 
		
	

	}

}
