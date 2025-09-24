package com.tech;

import java.util.Optional;

public class Test {
	
	 
	
	public static String getName(int id) {
		
		Optional.of(null);//NullPointerException
		return null;
		
	}
	
	public static void main(String[] args) {
		
	   
		String name = Test.getName(100);
		System.out.println(name);
	}

}
