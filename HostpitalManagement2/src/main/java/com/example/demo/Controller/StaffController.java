package com.example.demo.Controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Entity.Staff;
import com.example.demo.Service.StaffService;

@RestController
public class StaffController {
@PostMapping ("addStaff")
	String addStaff(@RequestBody Staff staff)
	{
		StaffService ss = new StaffService();
		String msg = ss.saveStaff(staff);
		return msg;
				}
	
}
