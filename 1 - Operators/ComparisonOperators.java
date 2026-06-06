package com.basics;

public class ComparisonOperators {
	public static void main(String[] args) {
		int a = 10;
		int b = 20;
		int c = 10;
		System.out.println((a < b) && (a == c) && (b < c));
		System.out.println(a == b);
		System.out.println(a == c);
		System.out.println(a != b);
		System.out.println(a != c);
		System.out.println(a < b);
		System.out.println(a >= b);
		System.out.println(a <= b);
		System.out.println(a >= c);
		System.out.println(!true);
	}
}
