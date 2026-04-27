package com.corejavaPROJECT;

public class Practise {
	
	 int eid;
     String ecompany;   //instance variables
    
    
    static int emid;    // static variables
    static String ename;


	public static void main(String[] args) {
		
		System.out.println("employee info");
		
		Practise e = new Practise();
		e.eid=1;
		e.ecompany="wipro";
		emid=01;
		ename="phani";
		System.out.println(e.eid);
		System.out.println(e.ecompany);
		System.out.println("employe eid: " + e.eid);
		System.out.println("employe ecompany: " + e.ecompany);
	   System.out.println("employe emid: " + emid);
	   System.out.println("employe ename: " + ename);
	   
	   System.out.println("*************");
	   
	   emid=02;
	   ename="venu";
	    System.out.println("employe : " + emid);
	    System.out.println("employe : "+ ename); 
	    System.out.println("employe eid: " + e.eid);
		System.out.println("employe ecompany: " + e.ecompany);
	    System.out.println("******************");
	    
	    
	    e.eid=2;
	    e.ecompany="cognizant";
	    System.out.println("employe eid:"+ e.eid);
	    System.out.println("employe ecompany:"+ e.ecompany);
	    System.out.println("employe eid: " + emid);
	    System.out.println("employe ename: "+ ename);
	    
	    System.out.println("*************88");
	    emid=03;
	    ename="abhishek";
	    System.out.println("employe eid:"+ e.eid);
	    System.out.println("employe ecompany:"+ e.ecompany);
	    System.out.println("employe eid: " + emid);
	    System.out.println("employe ename: "+ ename);
	    
	    
	    
	    
	   
	   
	}

}
