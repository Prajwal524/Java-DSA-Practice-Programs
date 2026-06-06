package com.Numbers;

public class NeonNumberAll {

	public static int neon(int num) {

		int sqr_num = num * num;
		int sum = 0;
		while (sqr_num > 0) {
			int rem = sqr_num % 10;
			sum = sum + rem;
			sqr_num /= 10;
		}
		return sum;
	}

	public static void main(String[] args) {
		for (int k = 1; k <= 100000; k++) {
			int num = k;
			int res = neon(num);

			if (res == num) {
				System.out.println(res);
			} 
		}
	}

}
