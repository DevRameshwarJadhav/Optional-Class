package com.tech;

import java.util.Optional;

public class Get_Method {
	
	public static Optional<String> getName(int id){
		String s=null;
		return Optional.ofNullable(s);
	}
	
	
	public static void main(String[] args) {
		
		Optional<String>name=getName(101);
		
		String string = name.get();//it throws the NoSuchElementException if element not present
		//if element is present then return value
		System.out.println(string);
		
	}

}
