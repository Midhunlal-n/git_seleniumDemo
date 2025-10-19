package com.example;

public class nestedLoops {

	public static void main(String[] args) {

		/*
		 * 
		 * while --> 2 for ---> 2 do-while --> 2
		 * 
		 * 
		 * 
		 */

		int i = 0;
		int count = 0;

		while (i < 2) {
			for (int j = 0; j < 2; j++) {
				int k = 0;
				do {
					System.out.println("i--->" + i + "  j--->" + j + "  k--->" + k);
					k++;
					count++;
				} while (k < 2);

			}
			i++;
		}

		System.out.println("Total count is : " + count);

	}

}
