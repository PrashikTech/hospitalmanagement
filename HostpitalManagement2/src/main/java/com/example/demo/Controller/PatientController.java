package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Patient;
import com.example.demo.Service.PatientServcie;

@RestController

public class PatientController {
@PostMapping("addPatient")
	String addPatient(@RequestBody Patient patient) {
	PatientServcie ps= new PatientServcie();
	return ps.savePatient(patient);
		
	}
	
}
