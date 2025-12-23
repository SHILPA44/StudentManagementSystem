package com.studentapp;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

public class Main4 {

		private static List<Student> studentList;
		private static Scanner scan;
		public static void main(String[] args) {
			System.out.println("*********** Student Management System ***********");
			
			studentList = new ArrayList<Student>();
			while(true) {
				System.out.println("******** Welcome ********");
			System.out.println("Select an Option...");
			System.out.println("1. Register a Student");
			System.out.println("2. Find Student with studentId");
			System.out.println("3. List All student Information");
			System.out.println("4. List student information in Sorted Order");
			System.out.println("5. Exit");
			
			//Read Input from the terminal!!!!
			scan = new Scanner(System.in);
			int option = scan.nextInt();
			
			switch (option) {
			case 1: 
				enrollStudent(scan);
				break;
			case 2:
				findStudentById(scan);
				break;
			case 3:
				printAllStudentData();
				break;
			case 4:
				sortByName(scan);
				break;
			case 5:
				exit();
				break;
				
			default: System.out.println("Invalid option selected!... Enter between 1 to 5");
			}
			}
	}
			
			
		
			private static void exit() {
			System.exit(0);
			
		}

			private static void sortByName(Scanner scan2) {
				Comparator<Student> studentNameCompartor = (o1,o2) ->o1.getName().compareTo(o2.getName());
				/*
				 * new Comparator<Student>() {
				 * 
				 * @Override public int compare(Student o1, Student o2) {
				 * 
				 * return o1.getName().compareTo(o2.getName()); } };
				 */
				Collections.sort(studentList, studentNameCompartor);
				printAllStudentData();
			
		}

			private static void printAllStudentData() {
				
				if(studentList.size()>0) {
					
				
			System.out.println("----------PRINT All Student Data----------");
			for(Student student : studentList) {
				student.printStudentInfo();
			}
			System.out.println("------------**********--------------");
				}
				else {
					System.err.println("Student List is Empty!!! No Student Record Found");
				}
			
		}

			private static void findStudentById(Scanner scan2) {
				Student studentFound = null;
				System.out.println("Enter the Student Id");
				String studentId = scan2.next();
				try{
					studentFound= studentList
						.stream()
						.filter(student -> student.getStudentId().equalsIgnoreCase(studentId))
						.findFirst()
						.orElseThrow(()-> new RuntimeException("No data found!!!"));
				}
				catch(RuntimeException e){
					System.err.println("Student with ID "+studentId+" not found!!");
				}
				studentFound.printStudentInfo();	
			}
			

			private static void enrollStudent(Scanner scan2) {
				
				System.out.println("Enter the Student name");
				String studentName = scan2.next();
				
				System.out.println("Enter the Student Age");
				int studentAge = scan2.nextInt();
				
				System.out.println("Enter Student Id");
				String studentId = scan2.next();
				
				Student newStudent = new Student(studentName, studentAge,studentId );
				studentList.add(newStudent);
				while(true) {
					System.out.println("Enter the course to be enrolled!!....Type Done to exit");
					String courseName = scan2.next();
					if(courseName.equalsIgnoreCase("done")) {
						break;
					}
					newStudent.enrollCourse(courseName);
				}
				newStudent.printStudentInfo();
		}

			
}

			