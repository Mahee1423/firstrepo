package com.collections;

public class Mobile implements Comparable<Mobile> {

	String model;
	String brand;
	Double price;
	
	
	public Mobile(String model, String brand,Double price) {
		super();
		this.model = model;
		this.brand = brand;
		this.price = price;
	}


	@Override
	public String toString() {
		return "Mobile [model=" + model + ", brand=" + brand + ", price=" + price + "]";
	}


	@Override
	public int compareTo(Mobile o) {
		if(this.price>o.price) {
			return 1;
		}else if(this.price<o.price) {
			
		}
		return 0;
	}

//
//	@Override
//	public int compareTo() {
//		
//		if(this.brand>o.brand) {
//			return 1;
//		}
//		else if(this.brand<o.brand){
//			return +1;
//			
//		}
//			return 0;
//		
//		
//	}
	
	
	
	
	
	

}
