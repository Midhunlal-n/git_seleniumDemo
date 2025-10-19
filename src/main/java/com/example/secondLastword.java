package com.example;

public class secondLastword {

	public static void main(String[] args) {
	String example ="This is a java class";
	String[] split = example.split(" ");
	System.out.println("Second Last word: " +split[split.length-2]);

	}

}