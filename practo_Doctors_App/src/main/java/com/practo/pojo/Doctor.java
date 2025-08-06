package com.practo.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Doctor {
	private int id;
    private String name;
    private String speciality;
    private String location;
    private int experience;
    private int fee;
    private int rating; 
    private int reviews;
}
