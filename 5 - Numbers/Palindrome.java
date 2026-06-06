package com.Numbers;

public class Palindrome {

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

		int num = 1234321;
		int rev = reverse(num);
		if (num == rev) {
			System.out.println("palindrome");
		} else {
			System.out.println("not palindrome");
		}

	}

}
