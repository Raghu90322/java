package com.costructors;

public class Student{
	int studentId;
	String studentName;
	String course;
	
	Student(int studentId,String studentName,String course){
		this.studentId = studentId;
		this.studentName=studentName;
		this.course=course;
	}
	
	public Student(int id, Student st) {
		studentId = st.studentId;
		studentName = st.studentName;
		course=st.course;
		
	}
	

	void display() {
		System.out.println("Student ID:"+ studentId);
		System.out.println("Student Name:"+ studentName);
		System.out.println("Student Course:"+ course);
	}

	public static void main(String[] args) {
		
		Student st = new Student(101,"raghu","JFS");
		st.display();
		Student st1 = new Student(102,st);
		st1.display();


	}

}
