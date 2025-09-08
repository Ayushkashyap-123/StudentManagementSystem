package com.StudentManagement.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.StudentManagement.entity.Student;
import com.StudentManagement.repository.StudentRepository;

@Service
public class StudentServiceImplementation implements StudentService {
	
	@Autowired
	private StudentRepository studentrepo;

	@Override
	public Student saveStudent(Student student) {
		return studentrepo.save(student);
	}

	@Override
	public void updateStudent(Student student) {
		int id = student.getId();
		if(id !=0) {
			studentrepo.save(student);
		}
	}
	
	@Override
	public List<Student> getStudent() {
		return studentrepo.findAll();
	}

	@Override
	public void deleteStudent(int id) {
		studentrepo.deleteById(id);
		
	}

}
