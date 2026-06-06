package com.Numbers;

public class PerfectNumberTill10k {

	public static int check_perfect(int n) { // perfect number
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		return sum;
	}

	public static void main(String[] args) {

		for (int k = 1; k <= 10000; k++) { // Perfect number from 1 to 10000
			int num = k;
			int sum = check_perfect(num);
			if (sum == num) {
				System.out.println(num);
			}
		}

	}

}
