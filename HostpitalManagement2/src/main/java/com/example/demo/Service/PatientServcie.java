package com.example.demo.Service;

import com.example.demo.Entity.Patient;

public class PatientServcie {

	public String savePatient(Patient patient) {
		
		return patient.getName() + " You are added";
	}
}
