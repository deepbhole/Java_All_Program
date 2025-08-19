package day19_TypeCasting;

  //Cat  ct  =(Cat)  an;
//	A	 B      C    D

class Animal{}

class Dog extends Animal{}
class Cat extends Animal{}

public class TypecastingObject2 {

	public static void main(String[] args) {
		
		//Rule 1: conversion is valid or not
		//The type of D and C must have some relationship(either parent to child or child to parent)
		
		//Animal an=new Dog(); 
		//Cat ct = (Cat)an; //valid as per rule 1  
		
		//Dog dg =new Dog();
		//Cat ct = (Cat)dg; //Invalid as per rule 1
		
		//Rule 2: assignment is valid or not
		//'C' must be either same or child of 'A'
		
		//Animal an= new Dog();
		//Cat ct=(Cat)an;   //valid as per rule 2
		
		//Animal an =new Dog();
		//Cat ct =(Dog) an;  //invalid as per rule 2
		
		
		//Rule 3: The underlying object type of 'D' must be either same or child of 'C'
		
		//Animal an=new Dog();
		//Cat ct =(Cat)an;  //invalid as per rule 3
		
		//Rule1, Rule2, Rule3
		Animal an=new Dog();
		Dog dg=(Dog)an; //Rule1-Yes, Ruel2-Yes, Rule2-Yes
		
				
	}

}
