package com.Numbers;

public class DigitCount {
	public static int digit_count(int num) {
		int digit = 0;
		for (; num > 0; Math.floor(num = num / 10)) {
			digit++;
		}
		return digit;

	}

	public static void main(String[] args) {
		int num = 1234;
		System.out.println(digit_count(12367890));
	}

}
