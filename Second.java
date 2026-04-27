package com.corejavaPROJECT;

public class Second {
	
		 static  String thing;
			
		 String name;
		 int a;
		 
		public static void main(String[] args) {
			
			Second d = new Second();
			d.name="audi";
			d.a=1;		
			
			thing="car";
			System.out.println("objectname= "+ thing);
			
			System.out.println("name=  "  + d.name);
			System.out.println("car= "+ d.a);
			System.out.println("**********************");
			
			System.out.println("objectname= "+ thing);
			
			d.name="benz";
			d.a=2;
			System.out.println("name=  "  + d.name);
			System.out.println("car= "+ d.a);
			
			d.name="thar";
			d.a=3;

			System.out.println("***************");
			System.out.println("objectname= "+ thing);
			System.out.println("name=  "  + d.name);
			System.out.println("car= "+ d.a);

	}

}
