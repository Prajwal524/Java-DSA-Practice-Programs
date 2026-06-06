package com.basics;

public class EnhancedTernaryOperator {
	public static void main(String[] args) {
		int x = 89;
		int y = 45;
		int z = 71;
		int enhancedMax = (x > y && x > z) ? x : (y > x && y > z) ? y : z;
		System.out.println(enhancedMax);
	}
}
