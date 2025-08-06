package com.practo.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.practo.dto.DoctorDTO;
import com.practo.entity.DoctorEntity;
import com.practo.repository.DoctorRepo;
@Service
public class DoctorService 
{
	@Autowired
	  DoctorRepo doctorRepo;
	
	

	public DoctorService(DoctorRepo doctorRepo) {
		super();
		this.doctorRepo = doctorRepo;
	}



	public String addDoctors(DoctorDTO doctorDTO) {
		
		
		DoctorEntity doctorEntity=new DoctorEntity();
		doctorEntity.setName(doctorDTO.getName());
		doctorEntity.setSpeciality(doctorDTO.getSpeciality());
		doctorEntity.setLocation(doctorDTO.getLocation());
		doctorEntity.setExperience(doctorDTO.getExperience());
		doctorEntity.setFee(doctorDTO.getFee());
		doctorEntity.setRating(doctorDTO.getRating());
		doctorEntity.setReviews(doctorDTO.getReviews());
		
		doctorRepo.save(doctorEntity);
		return "Doctor Data Add Success";
		
	}



	public List<DoctorDTO> retriveDoctors(String locaton, String speciality) 
	{
		List<DoctorEntity> dentity=doctorRepo.findByLocationIgnoreCaseAndSpecialityIgnoreCase(locaton, speciality);
		// TODO Auto-generated method stub
		List<DoctorDTO>dDto=new ArrayList<>();
		for(DoctorEntity de  : dentity)
		{
			DoctorDTO doctorDTO=new DoctorDTO();
			doctorDTO.setName(de.getName());
			doctorDTO.setSpeciality(de.getSpeciality());
			doctorDTO.setLocation(de.getLocation());
			doctorDTO.setExperience(de.getExperience());
			doctorDTO.setFee(de.getFee());
			doctorDTO.setRating(de.getRating());
			doctorDTO.setReviews(de.getReviews());
			
			dDto.add(doctorDTO);
		}
		  return dDto;
	}
	

}
