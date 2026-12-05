package com.oops;

public class Encapsulation01 {
	private String vehicleNum;
	private String vehicletype;
	private String OwnerName;
	
	public String getVehicleNum() {
		return vehicleNum;
	}


	public void setVehicleNum(String vehicleNum) {
		this.vehicleNum = vehicleNum;
	}


	public String getVehicletype() {
		return vehicletype;
	}


	public void setVehicletype(String vehicletype) {
		this.vehicletype = vehicletype;
	}


	public String getOwnerName() {
		return OwnerName;
	}


	public void setOwnerName(String ownerName) {
		OwnerName = ownerName;
	}

	
   public static void main(String[] args) {
	   Encapsulation01 v=new Encapsulation01();
	   v.setVehicleNum("AP168899");
	   v.setOwnerName(" narsi");
	   v.setVehicletype("BMW");
	   
	    
	}


	


	

	
}




	