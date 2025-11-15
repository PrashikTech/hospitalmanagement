package com.example.demo.Service;

import com.example.demo.Entity.Staff;

public class StaffService {

	public String saveStaff(Staff staff){
		if (staff.getAge()<18) {
			return "you are not eligible";
			
		}
		return "you are added";
		
	}
	
}
