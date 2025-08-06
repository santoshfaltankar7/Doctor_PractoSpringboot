package com.practo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.practo.entity.DoctorEntity;

@Repository
public interface DoctorRepo extends JpaRepository<DoctorEntity, Integer>
{
    List<DoctorEntity> findByLocationIgnoreCaseAndSpecialityIgnoreCase(String location, String speciality);


}
