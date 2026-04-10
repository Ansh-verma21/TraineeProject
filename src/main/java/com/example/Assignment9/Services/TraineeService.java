package com.example.Assignment9.Services;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.Assignment9.Entities.Trainee;
import com.example.Assignment9.Repository.TraineJpaRepository;

@Service
public class TraineeService {
	Scanner sc=new Scanner(System.in);
	@Autowired
	private TraineJpaRepository traineeService;
	public  List<Trainee> fetchAll(){
		return traineeService.findAll();
	}
	public Trainee findById(int id) {
		 Optional<Trainee> op= traineeService.findById(id);
		 if(op.isPresent())
		 {
			 return op.get();
		 }
		 else
		 {
			 System.out.println("Not present");
			 return null ;
		 }
		
	}
	public boolean deleteById(int id) {
		if(traineeService.existsById(id))
		{
			traineeService.deleteById(id);
			return true;
		}
		else
		{
			
			System.out.println("Not available id");
			return false;
		}
	}
	public List<Trainee> byName(String name)
	{
		return traineeService.findByTraineeName(name);
	}
	public Trainee insert(Trainee t)
	{
		try {
		Trainee k=traineeService.save(t);
		return k;
		}
		catch(Exception e)
		{
			return null;
		}
		
	}
	public Trainee update(int i,Trainee tt) {
		Trainee t=new Trainee();
		
		if(traineeService.existsById(i))
		{
			t.setTraineeId(i);
			
			t.setTraineeName(tt.getTraineeName());
			
			t.setTraineeDomain(tt.getTraineeDomain());
			
			t.setTraineeLocation(tt.getTraineeLocation());
			traineeService.save(t);
			
			return tt;
			
		}
		else
		{
			System.out.println("Id is wrong");
			return null;
		}
		
	}
	

}
