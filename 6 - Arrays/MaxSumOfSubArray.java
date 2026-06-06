package com.Arrays;

public class MaxSumOfSubArray {

	public static void main(String[] args) {
		int[] arr = { 4, 3, 2, 9, 5 };
		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			for (int j = i; j < arr.length; j++) {
				int sum = 0;
				int count = 0;
				for (int l = i; l <= j; l++) {
					sum += arr[l];
					count++;
				}
				if (sum > max && count == 3) {
					max = sum;
				}
			}
		}
		System.out.println(max);

	}

}
