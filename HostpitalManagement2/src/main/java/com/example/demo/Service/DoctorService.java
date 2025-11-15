package com.example.demo.Service;

import com.example.demo.Entity.Doctor;

public class DoctorService {

public String saveDoctor(Doctor d){
		if (d.getAge()<18)
		{
			return d.getName()+ "you are not eligible";			
		}
		return d.getName()+ " you are added";
}
	
}
