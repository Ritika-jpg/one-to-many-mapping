package com.tka.entity;

import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Address {
	
	@Id
	@GeneratedValue(strategy= GenerationType.IDENTITY)
	private int aid;
	private String location;
	private String taluka;
	private String dist;
	
	@ManyToOne
	private Employee employee ;
	
	

	public Address() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Address(String location, String taluka, String dist,Employee employee) {
		super();
		this.location = location;
		this.taluka = taluka;
		this.dist = dist;
		this.employee = employee;
	}

	public Address(int aid, String location, String taluka, String dist) {
		super();
		this.aid = aid;
		this.location = location;
		this.taluka = taluka;
		this.dist = dist;
	}

	public int getAid() {
		return aid;
	}

	public void setAid(int aid) {
		this.aid = aid;
	}

	public String getLocation() {
		return location;
	}

	public void setLocation(String location) {
		this.location = location;
	}

	public String getTaluka() {
		return taluka;
	}

	public void setTaluka(String taluka) {
		this.taluka = taluka;
	}

	public String getDist() {
		return dist;
	}

	public void setDist(String dist) {
		this.dist = dist;
	}

	@Override
	public String toString() {
		return "Address [aid=" + aid + ", location=" + location + ", taluka=" + taluka + ", dist=" + dist + "]";
	}
	
	
	
	

}
