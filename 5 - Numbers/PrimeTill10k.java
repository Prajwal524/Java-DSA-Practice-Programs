package com.Numbers;

public class PrimeTill10k {
	
	public static int factor_count(int n) {

		int count = 0;
		for (int i = 1; i <= n; i++) {
			if (n % i == 0) {
				count++;
			}
		}
		return count;
	}

	public static void main(String[] args) {
		for (int k = 1; k <= 10000; k++) {
			int num = k;
			int count = factor_count(num);
			if (count == 2) {
				System.out.println(num);
			}
		}
	}

}
