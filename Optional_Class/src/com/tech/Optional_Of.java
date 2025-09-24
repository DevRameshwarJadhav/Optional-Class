package com.tech;

import java.util.Optional;

public class Optional_Of {
	
	
	public static Optional<String> getName(int sid) {
		
		String s=null;
		return Optional.of(s);//Throws NullPointerException
		
	}
	
	
	public static void main(String[] args) {
		
		Optional<String>name=getName(101);
		
		if(name.isPresent()) {
			System.out.println(name.get());
		}
	}

}
