package com.practo.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity

@Table(name="DOCTORSDATAS")
public class DoctorEntity 
{
	    @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    @Column(name="ID") 
	    private int id;
	    @Column(name="NAME")
	    private String name;
	    @Column(name="SPECIALITY")
	    private String speciality;
	    @Column(name="LOCATION")
	    private String location;
	    @Column(name="EXPERIENCE")
	    private int experience;
	    @Column(name="FEE")
	    private int fee;
	    @Column(name="RATING")
	    private int rating;
	    @Column(name="REVIEWS")
	    private int reviews;
		public String getName() {
			return name;
		}
		public void setName(String name) {
			this.name = name;
		}
		public String getSpeciality() {
			return speciality;
		}
		public void setSpeciality(String speciality) {
			this.speciality = speciality;
		}
		public String getLocation() {
			return location;
		}
		public void setLocation(String location) {
			this.location = location;
		}
		public int getExperience() {
			return experience;
		}
		public void setExperience(int experience) {
			this.experience = experience;
		}
		public int getFee() {
			return fee;
		}
		public void setFee(int fee) {
			this.fee = fee;
		}
		public int getRating() {
			return rating;
		}
		public void setRating(int rating) {
			this.rating = rating;
		}
		public int getReviews() {
			return reviews;
		}
		public void setReviews(int reviews) {
			this.reviews = reviews;
		}
	    
}
