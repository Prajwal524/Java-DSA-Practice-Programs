package com.Numbers;

public class AmstrongTill10k {
	public static int digit_count(int num) {
		int digit = 0;
		for (; num > 0; Math.floor(num = num / 10)) {
			digit++;
		}
		return digit;
	}

	public static int check_arm(int num) {
		int digit = digit_count(num);
		int rem = 0;
		int res = 0;
		while (num != 0) {
			rem = num % 10;
			res = res + (int) Math.pow(rem, digit);
			num = num / 10;
		}
		return res;
	}

	public static void main(String[] args) {
		for (int k = 1; k <= 10000; k++) {
			int num = k;
			int res = check_arm(num);
			if (res == num) {
				System.out.println(num);
			} 
		}
	}
}
// all amstrong numbers b/w 1 to 10000
