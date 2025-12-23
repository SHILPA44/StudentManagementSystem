package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main3 {
	public static List<Student> studentList;
	
	public static void main(String[] args) {
		System.out.println("*********** Student Management System ***********");
		System.out.println("******** Welcome ********");
		studentList = new ArrayList<Student>();
		
		//Read Input from the terminal!!!!
		Scanner scan = new Scanner(System.in);
		System.out.println("Enter Student name....");
		String name = scan.next();//if u want to read the input in string format u have to use next()
		System.out.println("You have entered the name: "+name);
		
		//To read integer values from the console/terminal
		//the readInt();
		System.out.println("Enter Student age");
		int age = scan.nextInt();
		System.out.println("The Student age is "+age);//if u want to read the input in int format you will use nextInt()
		
		
		Student s1; 

		s1 = new Student("Kajal", 19, "S-341");
		
		s1.enrollCourse("Java");
		s1.enrollCourse("DSA");
		s1.enrollCourse("Devops");

		
		Student s2 = new Student("Shilpa Mahadeva", 22, "S-123");
		s2.enrollCourse("Devops");
	

		
		Student s3 = new Student("Pallavi Mahadeva", 21, "S-124");
		s3.enrollCourse("Devops");


		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s3);
		
		
		Student result = findStudentById("S-123");
		System.out.println("Result"+ result);
		sortByName();
	}
	
		private static void sortByName() {
		Comparator<Student> studentNameCompartor = (o1,o2) ->o1.getName().compareTo(o2.getName());
		/*
		 * new Comparator<Student>() {
		 * 
		 * @Override public int compare(Student o1, Student o2) {
		 * 
		 * return o1.getName().compareTo(o2.getName()); } };
		 */
		Collections.sort(studentList, studentNameCompartor);
		System.out.println(studentList);
	}

		public static Student findStudentById(String studentId) {
			Student result = null;
			try{
				result= studentList
					.stream()
					.filter(x -> x.getStudentId().equalsIgnoreCase(studentId))
					.findFirst()
					.orElseThrow(()-> new RuntimeException("No data found!!!"));
			}
			catch(RuntimeException e){
				System.err.println("Student with ID "+studentId+" not found!!");
			}
			return result;
			
		}
	


}
