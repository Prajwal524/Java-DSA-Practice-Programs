package com.Numbers;

public class AvgOfFirst50PalindromeNumber {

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
		float sum = 0;
		int x = 50;
		for (int k = 1;; k++) {
			int num = k;
			int rev = reverse(num);
			if (num == rev) {
				sum += num;
				count++;
				if (count == x) {
					break;
				}

			}
		}
		System.out.println(sum/x);
	}

}
