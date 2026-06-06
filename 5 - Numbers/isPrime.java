package com.Numbers;

public class isPrime {
	public static boolean factor_count(int n) {

		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
			}
		}

		return count == 2;
	}

	public static void main(String[] args) {
		int num = 7;
		System.out.println(factor_count(num));

	}

}
