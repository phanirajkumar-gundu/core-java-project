package com.corejavaPROJECT;

public class Method {
	static void welcome1() {          //static method
		System.out.println("phani");
		Method p = new Method();
		p.welcome4();
		
	}
	static void welcome2() {
		welcome1();
		System.out.println("raj");
	
	}
	  void welcome3() {
		  System.out.println("kumar");
		 
		  
	  }
	  void welcome4() {
		  System.out.println("kumar");
		  welcome3();
		  
	  }

	public static void main(String[] args) {
		System.out.println("main method");
		welcome2();
	}

}
