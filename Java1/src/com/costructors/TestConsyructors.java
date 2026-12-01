package com.costructors;

public class TestConsyructors {
	int sid;
	String name;
	int marks;
	
	
	TestConsyructors(){
		System.out.println("no_arg constructor");
	}
	
	
	TestConsyructors(int a, String b,int c){
		System.out.println("paramater");
		sid=a;
		name =b;
		marks =c;
	}
	
	TestConsyructors(int d,int f, String e){
		System.out.println("paramater");
		sid=d;
		name =e;
		marks =f;
	}
	
	
	

	public static void main(String[] args) {
		System.out.println("Main method started");
		TestConsyructors ra = new TestConsyructors(01,"raghu",99);
		ra.constra();
		TestConsyructors ra1 = new TestConsyructors(02,"sai",93);
		ra1.constra();
		
		


		
		System.out.println("main method ended");
	}
		void constra () {
			System.out.println("****************************");
			System.out.println(sid);
			System.out.println(name);
			System.out.println(marks);
		}

	}


