package com.Numbers;

public class NeonNumber {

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

		int num = 9;   
		int res = neon(num);
		

		if (res == num) {
			System.out.println(" Neon number");
		} 
		else {
			System.out.println(" not a neon number");
		}

	}

}
