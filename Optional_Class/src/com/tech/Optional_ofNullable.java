package com.tech;

import java.util.Optional;

public class Optional_ofNullable {
	
	public static Optional<String> getName(int id){
		String s=null;//it can contain the null value
		return Optional.ofNullable(s);
	}
	
	public static void main(String[] args) {
		
		Optional<String> name=getName(101);
		
		if(name.isPresent()) {
			System.out.println(name.get());
		}
		
		
	}

}
