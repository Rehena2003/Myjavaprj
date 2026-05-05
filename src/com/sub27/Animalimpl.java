package com.sub27;

public class Animalimpl {

	public static void main(String[] args) {
		
		Animal a1=new Animal();
		
		Dog d1=new Dog();
		
		
		
		a1.sound();
		d1.setSpecie("Dog");
		
		d1.setDomestic(true);
		d1.sound();              //polymorphism runtime
		
		
		
		if (d1.isDomestic()) {
			System.out.println(d1.specie  + " is domestic ");
		}
		else {
			System.out.println(d1.specie  + " is not domestic ");
		}
	

	}

}
