package com.Arrays;

import java.util.Arrays;

public class Right_Shift_By_One {

	public static int[] right_shift_by_one(int arr[]) {

		int temp = arr[arr.length - 1];

		for (int i = arr.length - 2; i >= 0; i--) {
			arr[i + 1] = arr[i];
		}

		arr[0] = temp;

		return arr;

	}

	
	public static void main(String[] args) {
		int[] arr = { 10, 20, 30, 40, 50 };
		int[] res = right_shift_by_one(arr);

		System.out.println(Arrays.toString(arr));
	}

}

// clock wise direction 4202 times
