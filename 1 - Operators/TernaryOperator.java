package com.basics;

public class TernaryOperator {
	public static void main(String[] args) {
		int a = 89;
		int b = 45;
		int c = 171;
		int max = (a > b) ? (a > c) ? a : b : (b > c) ? b : c;
		System.out.println(max);
	}
}
