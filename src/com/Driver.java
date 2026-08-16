package com;

public class Driver {
	private String Category;
	private int DriverId;
	private String DriverName;
	private double TotalDistance;	
		 public Driver() {
	}
   public Driver(String Category , int DriverId, String DriverName, double TotalDistance) {
	   this.Category = Category;
	   this.DriverId = DriverId;
	   this.DriverName = DriverName;
	   this.TotalDistance = TotalDistance;
   }
   public String getCategory() {
	return Category;
   }
   public void setCategory(String Category) {
	this.Category = Category;
   }
   public int getDriverId() {
	return DriverId;
   }
   public void setDriverid(int DriverId) {
	this.DriverId = DriverId;
   }
   public String getDriverName() {
	return DriverName;
   }
   public void setDriverName(String DriverName) {
	this.DriverName = DriverName;
   }
   public double getTotalDistance() {
	return TotalDistance;
   }
   public void setTotaldistance(double TotalDistance) {
	this.TotalDistance = TotalDistance;
   }
}