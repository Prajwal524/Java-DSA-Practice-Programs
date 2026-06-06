package com.Strings;

public class CompareTwoCharArray {

	public static boolean comparetwoCharArray(char[] arr, char[] brr) {

		if (arr.length != brr.length) {
			return false;
		}

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != brr[i]) {
				return false;
			}
		}
		return true;

	}

	public static void main(String[] args) {

		char[] arr = { 'h', 'e', 'l', 'l', 'o' };
		char[] brr = { 'h', 'e', 'l', 'l', 'm' };

		System.out.println(comparetwoCharArray(arr, brr));

	}

}
