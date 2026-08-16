package com;
public class Travel {
    public boolean isCarDriver(Driver driver) {
    	if(driver.getCategory().equals("car")) {
    		return true;
    	}
    	return false;
    }
    public String retrivebyDriverId(Driver[] drivers, int DriverId) {
    	for(Driver d : drivers) {
    		if(d.getDriverId() == DriverId) {
    			return "  Driver name is    "   +   d.getDriverName()
    			    +   "  belonging to the category   "   +  d.getCategory()
    			    +    "  travel distance   "   +  d.getTotalDistance()
    			    +     "  KM so far ";
    		}
    	}
    	return "";	
    	}
    
     public int retriveCountOfDriver(Driver[] drivers,String category) {
    	 int count = 0;
    	 for(int i = 0; i< drivers.length ; i++) {
    		 if(drivers[i].getCategory().equals(category)) {
    			 count++;
    		 }
    	 }
    	 return count;
     }
    public  Driver[] retriveDriver(Driver[] drivers,String Category) {
    	Driver[] result = new Driver[retriveCountOfDriver(drivers,Category)];
     int index = 0;
     for(int i = 0; i< drivers.length ; i++) {
		 if(drivers[i].getCategory().equals(Category)) {
			 result[index] = drivers[i];
			 index++;
		 }
     }
     return result;
}
}
