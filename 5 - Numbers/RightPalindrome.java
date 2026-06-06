package com.Numbers;

public class RightPalindrome {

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

		int k = 1;
		int rows = 7;
		for (int i = 1; i <= rows; i++) {
			for (int j = 1; j <= i; ) {
				
				if (k == reverse(k)) {
					System.out.print(k + " ");
					j++;
				}
				k++;
			}
			System.out.println();
		}

	}

}
