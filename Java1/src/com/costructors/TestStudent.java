package com.costructors;

public class TestStudent {
	int stid;
	String stname;
	int marks;

	TestStudent() {
		this(1);

	}

	public TestStudent(int stid) {
		this(stid, "raghu");
		
	}

	public TestStudent(int stid, String stname) {
		this(stid, stname, 99);
		
	}

	public TestStudent(int stid, String stname, int marks) {
		this.stid=stid;
		this.stname=stname;
		this.marks=marks;
		
	}

	public static void main(String[] args) {
		TestStudent obj = new TestStudent();
		obj.car();

	}

	void car() {
		System.out.println("Student Id : " + stid);
		System.out.println("Student Name: " + stname);
		System.out.println("Student Marks: " + marks);

	}

}
