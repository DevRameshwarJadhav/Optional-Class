package com.tech;

import java.util.Optional;

public class Empty {
	
	public static Optional<String> getName(int id){
		
		Optional.empty();
		return null;
	}
	
	public static void main(String[] args) {
		
		Optional<String>name=getName(101);
		
	}

}
