package com.Numbers;

public class KrishnaMurthyNumber {

	public static int fact(int num) {
		int res = 1;
		for (int i = num; i >= 1; i--) {
			res = res * i;
		}
		return res;
	}

	public static int knumber(int n) {
		int sum = 0;
		while (n > 0) {
			int rem = n % 10;
			sum = sum + fact(rem);
			n = n / 10;
		}
		return sum;
	}

	public static void main(String[] args) {
		int n = 123;
		int res = knumber(n);

		if (res == n) {
			System.out.println(" krishna murthy number");
		} 
		else {
			System.out.println(" not a krishna murthy number");
		}

	}
}
