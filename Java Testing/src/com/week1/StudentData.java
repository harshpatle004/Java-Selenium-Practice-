package com.week1;


/*		variable is a refrence  of the location where data stores 
 * 
 * 
 * 			Memory Allocation and deallocation is managed by JVM - java virtual machine 
 * 
 * types of variable - 
 * 1. Local variable - a variable created inside any block or and method know as local variable 
 * 
 * 			Scope - Local variable can be access only inside method or block 
 * 			Memory Allocation - At the time of method execution
 * 			Memory deAllocation - After method execution   
 * 
 * 
 * 
 * 2. Instance variable - If any variable created inside class but outside  of any method or block without static keyword 
 * 							so its known as instance variable 
 * 
 * 			Scope - within object  
 * 			Memory Allocation - When object is created 
 * 			Memory deAllocation - When object is destroy  
 * 
 * 
 * 
 * 3. Static variable - If any variable created inside class but outside  of any method or block with static keyword 
 * 							so its known as Static variable 
 * 
 * 			Scope - within class  
 * 			Memory Allocation - When class is loaded 
 * 			Memory deAllocation - When class is unloaded 
 * 
 * Note - Static memory created only one time and shared with all the objects.
 * 			if u want to use any common property so use static keyword
 */


public class StudentData {
	
//			Instance variable
			int id ;
			String name ;
			
			public void display() {
				System.out.println(id);
				System.out.println(name);
				
			}
			
			public static void main(String args[]) {
				
//				Local variable 
				int marks = 69 ;
				
				System.out.println("marks obtain by student : "+ marks);
				
//				Object - to call the class member object is required 
				StudentData s1 = new StudentData() ;
				s1.id = 101 ;
				s1.name = "Harsh" ;
				
				s1.display();
			}

}
