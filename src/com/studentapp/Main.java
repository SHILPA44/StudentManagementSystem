package com.studentapp;

import java.util.*;

public class Main {
	
	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		System.out.println("******** Welcome ********");
		
		Student s1; 

		s1 = new Student("Kajal", 19, "S-341");
		
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("Devops");
//		s1.enrollCourse("C#");		
		s1.printStudentInfo();
		
		Student s2 = new Student("Shilpa Mahadeva", 22, "S-123");
		s2.enrollCourse("Devops");
		s2.enrollCourse("DSA");
		s2.printStudentInfo();
		
		Student s3 = new Student("Pallavi Mahadeva", 21, "S-124");
		s3.enrollCourse("Devops");
		s3.enrollCourse("DSA");
		s3.printStudentInfo();	
		
		
	}
		
	

}
