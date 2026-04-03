package com.klu.model;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Student {
	private int id =15;
	private String name="LeelaRohith";
	private String Gender="Male";
	@Autowired
	private Certification certification;
	public void displaystudent() {
		System.out.println("Student ID"+id);
		System.out.println("Student name"+name);
		System.out.println("Student Gender"+Gender);
		
		System.out.println("Certification ID: " + certification.getId());
        System.out.println("Certification Name: " + certification.getName());
        System.out.println("Completion Date: " + certification.getDateOfCompletion());
	}

}
