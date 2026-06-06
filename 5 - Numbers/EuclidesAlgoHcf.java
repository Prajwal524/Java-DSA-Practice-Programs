package com.Numbers;

public class EuclidesAlgoHcf {

	public static void main(String[] args) {
		int a = 12;
		int b = 24;
		while (a != b) {
			if (a > b) {
				a = a - b;
			}
			
			else {
				b = b - a;
			}
		}
		System.out.println(a);
	}

}
