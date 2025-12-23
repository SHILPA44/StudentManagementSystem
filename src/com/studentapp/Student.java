package com.studentapp;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class Student {
	
	private String name;
	private int age;
	private String studentId;
	private List<String> courses;
	
	public Student(String name, int age, String studentId) {
		super();
		if(validateAge(age) && validateName(name) && validateStudentId(studentId)) {
		this.name = name;
		this.age = age;
		this.studentId = studentId;
		courses = new ArrayList<String>(); //Intialization of courses!!
		}
	}
	
	
	

	public String getName() {
		return name;
	}




	public int getAge() {
		return age;
	}




	public String getStudentId() {
		return studentId;
	}




	public List<String> getCourses() {
		return courses;
	}




	public void enrollCourse(String course) {
		//contains() to check if a certain object is part of ArrayList
		//ArrayList is NonIdempotent in Nature, Duplicate elements are allowed
		if(validateCourseName(course)) {
			
		
		if(!courses.contains(course)) {
			courses.add(course);
			System.out.println("Student is enrolled to "+course+" successfully!!");
		}else {
			System.err.println("Student is already enrolled to the course "+ course);
		}
		}
	}
	
	public void printStudentInfo() {
		System.out.println("============== Student Info ==============");
		System.out.println("Student Name: " + name);
		System.out.println("Student Age: " + age);
		System.out.println("Student Id: " + studentId);
		System.out.println("Enrolled for: " + courses);
	}
	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", studentId=" + studentId + ", courses=" + courses + "]";
	}
	
	//Validation Methods 
	public boolean validateAge(int age) {
		if(age>=19 && age<=35) {
			return true;
		}else {
			System.err.println("Invalid age!!! Student Age needs to be between 19 and 35");
			return false;
		}
	}
	
	public boolean validateName(String name) {
		//kajal KAJAL Kajal
		//^-->starts with string
		//$-->ends with alphabets
		String nameRegex = "^[a-zA-Z\\s]+$";
		Pattern namePattern = Pattern.compile(nameRegex);
		Matcher nameMatcher = namePattern.matcher(name);
		if(nameMatcher.matches()) {
			return true;
		}else {
			System.err.println("Invalid Name!!! Please enter alphabets only");
			return false;
		}
	}
	
	public boolean validateStudentId(String studentId) {
		//"s-\\d+$
		String studentIdRegex = "S-[0-9]+$";
		Pattern studentIdPattern = Pattern.compile(studentIdRegex);
		Matcher studentIdMatcher = studentIdPattern.matcher(studentId);
		if(studentIdMatcher.matches()) {
			return true;
		}else {
			System.err.println("Invalid Student Id.... Use the format Eg... S-123");
			return false;
		}
	}
	
	public boolean validateCourseName(String course) {
		if(course.equalsIgnoreCase("Java") || course.equalsIgnoreCase("DSA") || course.equalsIgnoreCase("Devops")) {
			return true;
		}else {
			System.err.println("Invalid Course Name!!! Please select Courses from the list!! [Java,DSA,Devops]");
			return false;
		}
	}

}
//if u are going to have instance variable make sure u do validation check 