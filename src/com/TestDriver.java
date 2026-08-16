package com;

public class TestDriver {
	public static void main(String [] args) {
		  Driver d1 = new Driver("Car", 101, "kishore", 500);
	        Driver d2 = new Driver("Auto", 102, "jyothi", 300);
	        Driver d3 = new Driver("cycle", 103, "ira", 700);
	        Driver d4 = new Driver("bike", 109, "teja", 700);


	        Driver[] drivers = {d1, d2, d3 , d4};

	        Travel t = new Travel();

	        System.out.println(t.isCarDriver(d1));
	        System.out.println(t.retrivebyDriverId(drivers, 101));
	        System.out.println(t.retriveCountOfDriver(drivers, "Car"));
	    }
	}

