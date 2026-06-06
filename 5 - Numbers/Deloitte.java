
package com.Numbers;

// return the smallest integer greater than N, 
//whose sum is twice as same as the number in java

public class Deloitte {

	public static int sum_of_digit(int num) {
		int res = 0;
		while (num != 0) {
			int rem = num % 10;
			res = res + rem;
			num = num / 10;
		}
		return res;
	}

	public static void main(String[] args) {
		int N = 14;
		int num = N + 1;

		while (sum_of_digit(N) * 2 != sum_of_digit(num)) {
			num++;
		}
		System.out.println(num);

	}

}
