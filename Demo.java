package com.corejavaPROJECT;
public class Demo {
	
	static int a;
	static String name;     //static variable
	
	 String alphabetName;
	 int alphabetNum;      //instance variable
	
	public static void main(String[] args) {
		System.out.println("main method");
		
		Demo d = new Demo();
			d.alphabetNum=1;
			d.alphabetName="first alphabet a";
			
			a=26;
			name="alphabets";
			
			
			 System.out.println("alphabetNum= "+ d.alphabetNum);
			 System.out.println("name= "+ d.alphabetName);
		 System.out.println("aplhabetNum= "+ a);
		System.out.println("aplhabetName= "+ name);
			
		
	}

}
