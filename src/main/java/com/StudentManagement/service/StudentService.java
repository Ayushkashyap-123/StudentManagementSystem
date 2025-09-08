package com.StudentManagement.service;

import java.util.List;

import com.StudentManagement.entity.Student;

public interface StudentService {
	
	public Student saveStudent(Student student);
	public void updateStudent(Student student);
	public List<Student>  getStudent();
	public void deleteStudent(int id);

}
