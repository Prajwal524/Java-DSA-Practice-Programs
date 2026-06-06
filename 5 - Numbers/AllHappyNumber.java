package com.Numbers;

public class AllHappyNumber {

	public static int check_happy(int num) {
		int res = 0;
		while (num != 0) {
			int rem = num % 10;
			res = res + (rem * rem);
			num = num / 10;
		}
		return res;
	}

	public static void main(String[] args) {
		for (int k = 1; k < 100 ; k++) {
			int num = k;
			int res = check_happy(num);

			while (res != 1 && res != 4) {
				res = check_happy(res);
				System.out.println(res);
			}

			if (res == 1 || res == 4) {
				System.out.println("Happy Number");
			} else {
				System.out.println("Not Happy Number");
			}

		}
	}

}