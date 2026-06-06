package com.Arrays;

public class MaxElement {

	public static int maxElement(int arr[]) {
		int max_val = arr[0]; // Integer.MIN_VALUE
		for (int i = 0; i < arr.length; i++) {
			int cur_val = arr[i];
			if (cur_val > max_val) {
				max_val = cur_val;
			}
		}
		return max_val;
	}

	public static void main(String[] args) {
		int arr[] = { -10, -39, -389, 16, 37, 90 };
		int res = maxElement(arr);
		System.out.println(res);

	}

}
