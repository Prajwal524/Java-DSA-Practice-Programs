package com.Numbers;

public class PerfectNumber {
	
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
		
		int n = check_perfect(6); 
		int sum = 0;
		for (int i = 1; i < n; i++) {
			if (n % i == 0) {
				sum += i;
			}
		}
		if (sum == n) {
			System.out.println("perfect no");
		} 
		else 
		{
			System.out.println("not a perfect no");
		}
	}

}
