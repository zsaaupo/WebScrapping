package com.example.demo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.example.demo.model.StudentModel;
import com.example.demo.service.StudentService;

@RestController
public class StudentController {
	
	@Autowired
	private StudentService service;
	
	@PostMapping("/CRUD/create")
	public StudentModel Create(@RequestBody StudentModel studentModel) {
		
		return service.Create(studentModel);
		
	}
	
	@GetMapping("/CRUD/readall")
	public List<StudentModel> ReadAll() {
		return service.ReadAll();
	}
	
	@GetMapping("/CRUD/read/{id}")
	public StudentModel Read(@PathVariable int id) {
		return service.Read(id);
	}
	
	@PutMapping("/CRUD/update")
	public StudentModel Update(@RequestBody StudentModel studentModel) {
		return service.Update(studentModel);
	}
	
	@DeleteMapping("/CRUD/delete/{id}")
	public String Delete(@PathVariable int id) {
		return service.Delete(id);
	}
}
