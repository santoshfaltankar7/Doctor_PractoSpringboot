package com.practo.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.practo.dto.DoctorDTO;
import com.practo.service.DoctorService;

@RestController
@RequestMapping("/api/doctors")
public class DoctorController
  {
	@Autowired
	 DoctorService doctorService;
	
	@PostMapping
	public String createDoctors(@RequestBody DoctorDTO doctorDTO)
	{
		return doctorService.addDoctors(doctorDTO);
		
	}
	
	@GetMapping("/search")
	public List<DoctorDTO> getDoctors(@RequestParam String location, @RequestParam String speciality)
	{
		
		return doctorService.retriveDoctors(location, speciality);
		
	}
	
 
  }
