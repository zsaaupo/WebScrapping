package com.example.demo.service;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.StudentModel;
import com.example.demo.repository.StudentRepository;

@Service
public class StudentService {
	
	@Autowired
	private StudentRepository repository;
	
	public StudentModel Create(StudentModel studentModel) {
		return repository.save(studentModel);
	}
	
	public List<StudentModel> ReadAll(){
		return repository.findAll();	
	}
	
	public StudentModel Read(int id) {
		return repository.findById(id).orElse(null);
	}
	
	public StudentModel Update(StudentModel studentModel) {
		StudentModel oldStudent = repository.findById(studentModel.getId()).orElse(null);
		oldStudent.setFull_name(studentModel.getFull_name());
		oldStudent.setClass_info(studentModel.getClass_info());
		oldStudent.setSection(studentModel.getSection());
		return repository.save(oldStudent);
	}
	
	public String Delete(int id) {
		repository.deleteById(id);
		return "Deleted";
	}
}
