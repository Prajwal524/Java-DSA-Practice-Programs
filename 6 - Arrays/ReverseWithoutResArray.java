package com.Arrays;

import java.util.Arrays;

public class ReverseWithoutResArray {

	public static int[] rotate_string_anti(int arr[]) {

		int temp = arr[0];

		for (int i = 1; i < arr.length; i++) {
			arr[i - 1] = arr[i];
		}
		arr[arr.length - 1] = temp;

		return arr;
	}

	public static void main(String[] args) {

		int [] arr = { 10, 20, 30, 40, 50 };

		System.out.println("Array before rotating");
		System.out.println(Arrays.toString(arr) + "\n");

		int [] res = rotate_string_anti(arr);

		System.out.println("Array after rotating");
		System.out.println(Arrays.toString(res) + "\n");
	}
}
