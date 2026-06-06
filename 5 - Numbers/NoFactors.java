package com.Numbers;

public class NoFactors {
	public static int factor_count(int n) {

		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
//				System.out.print(i + " ");
			}
		}

		return count;
	}

	public static void main(String[] args) {
		int num = 11;
		int res = factor_count(num);
		System.out.println(res);
	}
}