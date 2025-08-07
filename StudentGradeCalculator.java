package com.nit.Aug08;
import java.util.*;
public class StudentGradeCalculator {

	public static void main(String[] args) {
	Scanner sc= new Scanner(System.in);
	Student s= new Student("Manoj", 95);
	
	System.out.println("Student Detail ="+s);
	System.out.println("Student Detail ="+CalculateStudentGrade.calculateGrade(s));
	

	}

}
