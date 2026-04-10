package com.example.Assignment9.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.Assignment9.Entities.Trainee;
import com.example.Assignment9.Services.TraineeService;

@RestController
@RequestMapping("/trainees")
public class EmployeeController {
	
	@Autowired
	TraineeService iTraineeRepository;
	
	@GetMapping
	ResponseEntity<List<Trainee>> fetchAllTrainee() {
		 List<Trainee> l=iTraineeRepository.fetchAll();
		 if(l.size()!=0)
		 {
			 return new ResponseEntity<List<Trainee>>(l,HttpStatus.OK);
		 }
		 else
		 {
			 return new ResponseEntity<List<Trainee>>(l,HttpStatus.NOT_FOUND);
		 }
	}
	
	@GetMapping("/{id}")
	ResponseEntity<Trainee> fetchTraineeByID(@PathVariable("id") int id) {
	 Trainee t= iTraineeRepository.findById(id);
	 if(t!=null)
	 {
		return new ResponseEntity<Trainee>(t,HttpStatus.OK); 
	 }
	 else
	 {
		 return new ResponseEntity<Trainee>(t,HttpStatus.NOT_FOUND);
		 
	 }
	}
	
	@PostMapping
	ResponseEntity<Trainee> insertTrainee(@RequestBody Trainee t) {
		 Trainee ti=iTraineeRepository.insert(t);
		 if(ti!=null)
		 {
			 return new ResponseEntity<Trainee>(t,HttpStatus.CREATED); 
		 }
		 else
		 {
			 return new ResponseEntity<Trainee>(t,HttpStatus.BAD_REQUEST); 
		 }
	}
	@DeleteMapping("/{id}")
	ResponseEntity<String> deleteTrainee(@PathVariable("id") int id)
	{
		boolean b= iTraineeRepository.deleteById(id);
		if(b==true)
		{
			return new ResponseEntity<String>("Deleted",HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity<String>("Not Deleted enter valid id.",HttpStatus.BAD_REQUEST);
		}
	}
	@PutMapping("/{id}")
	ResponseEntity<Trainee> updateTrainee(@PathVariable("id") int id,@RequestBody Trainee t)
	{
		Trainee tu= iTraineeRepository.update(id,t);
		if(tu!=null)
		{
			return new ResponseEntity<Trainee>(tu,HttpStatus.OK);
		}
		else
		{
			return new ResponseEntity<Trainee>(tu,HttpStatus.BAD_REQUEST);
		}
		
	}
	
	@GetMapping("/byName")
	public ResponseEntity<List<Trainee>> getByName(@RequestParam("name") String name){
		List<Trainee> tn= iTraineeRepository.byName(name);
		if(tn.size()!=0)
		 {
			 return new ResponseEntity<List<Trainee>>(tn,HttpStatus.OK);
		 }
		 else
		 {
			 return new ResponseEntity<List<Trainee>>(tn,HttpStatus.NOT_FOUND);
		 }
		
		
	}

}
