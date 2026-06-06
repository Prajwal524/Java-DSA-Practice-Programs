package com.Numbers;

public class First50Palindrome {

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

		int count = 0;
		for (int k = 1; ;k++) {
			int num = k;
			int rev = reverse(num);
			if (num == rev) {
				System.out.println(num);
				count++;
				if (count == 50) {
					break;
				}

			}
		}

	}

}
