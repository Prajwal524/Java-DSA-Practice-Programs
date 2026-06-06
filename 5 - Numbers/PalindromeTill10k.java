package com.Numbers;

public class PalindromeTill10k {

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
		
		for (int k = 1; k <= 10000; k++) {
			int num = k;
			int rev = reverse(num);
			if (num == rev) {
				System.out.println(num);
			} 

		}

	}

}
