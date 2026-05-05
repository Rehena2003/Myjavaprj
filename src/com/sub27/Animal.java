package com.sub27;

public class Animal {
	
	protected String specie;
	protected boolean Domestic;
	
	public boolean isDomestic() {
		return Domestic;
	}

	public void setDomestic(boolean domestic) {
		this.Domestic = domestic;
	}

	public String getSpecie() {
		return specie;
	}
	
	void setSpecie(String specie1) {
		specie= specie1;
	}
	
	
	void move() {
		System.out.println("I am an animal. I move");
	}
	
	
	void sound() {
		System.out.println("I am an animal. I make sound");
	}
	
	

}
