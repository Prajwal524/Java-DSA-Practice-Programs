package com.Numbers;

public class DisariumAllNumber {

	public static int digit_count(int num) {
		int digit = 0;
		while (num != 0) {
			num = num / 10;
			digit++;
		}
		return digit;
	}

	public static int check_disarium(int num) {
		int digit = digit_count(num);
		int res = 0;
		while (num != 0) {
			int rem = num % 10;
			res = res + (int) Math.pow(rem, digit);
			digit--;
			num = num / 10;
		}
		return res;
	}

	public static void main(String[] args) {
		for (int k = 1; ; k++) {
			int num = k;
			int res = check_disarium(num);
			if (res == num) {
				System.out.println(res);
			} 
		}

	}

}
