package com.intro;

public class Methods {
	 int method1() {
		 return 10;
	 }
      float method2() {
    	  return 6.0f;
      }
      double method3() {
    	  return 80.0d;
      }
      char method4() {
    	  return 'a';  
      }
      boolean method5() {
    	  return false;
      }
      long method6() {
    	  return 123456;
      }
      short method7() {
    	  return 12;
      }
      byte method8() {
    	  return 127;
      }
      void show() {
			System.out.println("int=" + method1());
			System.out.println("float=" + method2());
			System.out.println("double=" + method3() );
			System.out.println("char=" + method4() );
			System.out.println("boolean=" + method5() );
			System.out.println("long=" + method6() );
			System.out.println("short=" + method7() );
			System.out.println("byte=" + method8() );
			
		}
	public static void main(String[] args) {
		Methods m=new Methods();
		m.show();
		
	}
	
}
