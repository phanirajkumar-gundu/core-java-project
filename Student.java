package com.corejavaPROJECT;

public class Student {
	int rollno;
	String studentName;     // instance variables
	
	static String instituteName;
	static int instituteID;   //STATIC VARIABLES

	public static void main(String[] args) {
	   System.out.println("student information");
	   System.out.println("obj 1 information");
	   Student phani = new Student();
	   phani.rollno=1;
	   instituteName="vcube";
	   instituteID=500;
	   phani.studentName="phani";
	   System.out.println(phani.rollno);
	   System.out.println(phani.studentName);
	   System.out.println("studentName: "+ phani.studentName);// ACCESSING INSTANCE VARIABLES
	   System.out.println("rollno: "+ phani.rollno);          // ACCESSING INSTANCE VARIABLES
	   System.out.println("instituteName: "+ instituteName);    // ACCESSING STATIC VARIABLES
	   System.out.println("instituteID: "+ instituteID);  // ACCESSING STATIC VARIABLES
	   System.out.println("***************");
	   System.out.println("obj 2 info");
	   Student venu = new Student();
	   venu.rollno=2;
	   venu.studentName="venu";
	   System.out.println("studentName: "+ venu.studentName);
	   System.out.println("rollno: "+ venu.rollno);          // ACCESSING INSTANCE VARIABLES
	   System.out.println("instituteName: "+ instituteName);    // ACCESSING STATIC VARIABLES
	   System.out.println("instituteID: "+ instituteID);  // ACCESSING STATIC VARIABLES
	   System.out.println("***************");
	   
	   System.out.println("obj 3");
	   Student abhishek = new Student();
	   abhishek.rollno=3;
	   abhishek.studentName="abhishek";
	   System.out.println("StudentName: "+ abhishek.studentName);
	   System.out.println("rollno: "+ abhishek.rollno);
	   System.out.println("instituteName: "+ instituteName);    // ACCESSING STATIC VARIABLES
	   System.out.println("instituteID: "+ instituteID);  // ACCESSING STATIC VARIABLES
	   System.out.println("***************");
	   System.out.println("obj 4");
	   Student vinay = new Student();
	   vinay.rollno=4;
	   vinay.studentName="vinay";
	   System.out.println("StudentName: "+ vinay.studentName);
	   System.out.println("rollno: " + vinay.rollno);
	   System.out.println("instituteName: "+ instituteName);
	   System.out.println("instituteID: "+ instituteID);
	   System.out.println("***********");
	   System.out.println("obh 5");
	   Student gupta = new Student();
	   gupta.rollno=5;
	   gupta.studentName="gupta";
	   System.out.println("StudentName: "+ gupta.studentName);
	   
	   
	   
	   
	   
	}

}
