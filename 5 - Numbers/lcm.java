package com.Numbers;

public class lcm {

	public static int find_lcm(int a, int b) {
		int lcm = 0;
		for (int i = Math.max(a, b); i <= a * b; i++) {
			if (i % a == 0 && i % b == 0) {
				return i;
			}
		}
		return 0;
	}

	public static void main(String[] args) {
		int a = 7;
		int b = 5;
		System.out.println(find_lcm(a, b));
	}
}
