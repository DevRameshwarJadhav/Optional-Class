package com.tech;

import java.util.Optional;

public class orElse {

	public static Optional<String> getName(int sid) {
		String s = null;
		return Optional.ofNullable(s);
	}

	public static void main(String[] args) {

		Optional<String> name = getName(101);

		if (name.isPresent()) {
			String string = name.get();
			System.out.println(string);
		} else {

			System.out.println(name.orElse("Default Value"));
		}

	}

}
