package com.corejavaPROJECT;

public class Eligible {
	
	int id;
	String name;
	
	class A{
		B b;                // island of isolation
	}
	class B{
		A a;
	}
	
	void method() {
		Eligible p=new Eligible();    // out of scope
		
		
		
	}
	
	public static void main(String[] args) {
		
		
		
		Eligible s = new Eligible();
		                                   //nullifying reference
		s.id=509;  
		s.name="phani";
		s = null; 
		System.out.println("nullifying reference");
		
		Eligible S1=new Eligible();
		Eligible S2=new Eligible();
		S1=S2;                                 //Reassigning reference
		 
		System.out.println("reassigning reference");
		
		new Eligible();    //anonymous reference
		
		A obj1 = new A ();
	    B obj2 = new B();
	    
	                                           // island of isolation
	    obj1.b = obj2;                    
	       obj2.a = obj1;
	        
	       obj1=null;
	       obj2=null;


		
		

	}

}
