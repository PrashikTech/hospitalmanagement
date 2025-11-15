package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Doctor;
import com.example.demo.Service.DoctorService;
@RestController
public class DoctorController {
	@PostMapping("addDoctor")
	String addDoctor(@RequestBody Doctor d)
	{
DoctorService ds= new DoctorService();
 return ds.saveDoctor(d);
 
	}
}
