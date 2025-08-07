package com.nit.Aug08;

public class CalculateStudentGrade {

	public static StudentGrade calculateGrade(Student student)
	{
		int marks=student.getMarks();
		char grade='0';
		if(marks>90)
		{
			grade='A';
		}
		else if(marks>=75)
		{
			grade='B';
		}
		else if(marks>=60)
		{
			grade='C';
		}
		else if(marks<60)
		{
			grade='D';
		}
		
		return new StudentGrade(student,grade);
	}
}
