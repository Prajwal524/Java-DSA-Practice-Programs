package com.Numbers;

public class GabrialHcf {

	public static void main(String[] args) {
		int a = 7;
		int b = 4;

		while (a != 0 && b != 0) {
			if (a > b) {

				a = a % b;
			} 
			else {
				b = b % a;
			}
		}
		
		if (a != 0) {
			System.out.println(a);
		} 
		else {
			System.out.println(b);
		}
	}

}
