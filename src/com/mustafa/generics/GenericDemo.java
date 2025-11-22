package com.mustafa.generics;

import java.util.ArrayList;
import java.util.List;

class Dog{
	public List<Dog> getDogList(){
		ArrayList<Dog> d=new ArrayList<Dog>();
		d.add(new Dog());
		d.add(new Dog());
		d.add(new Dog());
		return d;
	}
}

public class GenericDemo {

	public static void main(String[] args) {
		Dog d1=new Dog();
		Dog d2=d1.getDogList().get(0);
		System.out.println(d2);
		
		

	}

}
