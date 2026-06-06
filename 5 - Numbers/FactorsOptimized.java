package com.Numbers;

public class FactorsOptimized {

	public static void main(String[] args) {
//		int nums = 24;
//
//		for (int i = 1; i <= nums / 2; i++) {
//			if (nums % i == 0) {
//				System.out.println(i);
//			}
//		}
//		System.out.println(nums);

		int nums = 36;
		for (int i = 1; i <= Math.sqrt(nums); i++) {
			if (nums % i == 0) {
				System.out.println(i);
			}
		}

		for (int i = (int) Math.sqrt(nums); i >= 1; i--) {
			if (nums % i == 0 && nums / i != i) {

				System.out.println(nums / i);
			}
		}
	}

}
