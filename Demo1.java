package com.corejavaPROJECT;

public class Demo1 {
	
	
	static int hospitalid;
	static String hospitalname;   //static variables

    int doctorid;
    String doctorname;     //instance variables
	
	public static void main(String[] args) {
		
	hospitalid=1509;
	hospitalname="apollo";
	
	Demo1 d = new Demo1();
	d.doctorid=509;
	d.doctorname="sravan";
	
	System.out.println("hospitalid: "+ hospitalid);
	System.out.println("hospitalname: "+ hospitalname);
	
	System.out.println("doctorid: "+ d.doctorid);
	System.out.println("doctorname: "+ d.doctorname);
	
	System.out.println("***************");
	
	d.doctorid=510;
	d.doctorname="rajesh";
	System.out.println("hospitalid: "+ hospitalid);
	System.out.println("hospitalname: "+ hospitalname);
	
	System.out.println("doctorid: "+ d.doctorid);
	System.out.println("doctorname: "+ d.doctorname);
	
	d.doctorid=511;
	d.doctorname="raj";
	
	System.out.println("*************");
	System.out.println("hospitalid: "+ hospitalid);
	System.out.println("hospitalname: "+ hospitalname);
	System.out.println("doctorid: "+ d.doctorid);
	System.out.println("doctorname: "+ d.doctorname);

	}

}
