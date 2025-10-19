package com.example;

public class regexExample {

	public static void main(String[] args) {
	 String email ="example@cg.comm";
	 String pattern = "^[a-zA-z0-9]+@[a-zA-Z]+.com$";
	 if(email.matches(pattern)) {
		 System.out.println("Valid email");
	 }
	 else {
		 System.out.println("Invalid email");
	 }
	}
}

