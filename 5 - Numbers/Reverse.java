package com.Numbers;

public class Reverse {
	
	public static int reverse(int n) { // reverse number
		int rev = 0;
		while (n != 0) {
			int rem = n % 10;
			rev = (rev * 10) + rem;
			n = n / 10;
		}
		return rev;
	}

	public static void main(String[] args) {
		
		int rev = reverse(123);
		System.out.println(rev);

	}

}
