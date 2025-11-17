package com.tnsif.entityassignment2;

public class StudentInfoDemo {
	public static void main(String[] args) {
		
		StudentInfo s1=new StudentInfo();
		s1.setId(401);
		s1.setName("Ashwathi.V");
		s1.setYear(4);
		s1.setDepartment("EEE");
		s1.setGender("Female");
		System.out.println(s1);
		
		StudentInfo s2=new StudentInfo();
		s2.setId(402);
		s2.setName("Laura.J");
		s2.setYear(2);
		s2.setDepartment("BBM");
		s2.setGender("Female");
		System.out.println(s2);

		StudentInfo s3=new StudentInfo();
		s3.setId(403);
		s3.setName("Rowena.L");
		s3.setYear(3);
		s3.setDepartment("MCA");
		s3.setGender("Female");
		System.out.println(s3);
	}
}
