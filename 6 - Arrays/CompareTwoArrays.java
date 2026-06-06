package com.Arrays;

import java.util.Arrays;

public class CompareTwoArrays {

	public static boolean comapreTWOarrays(int[] arr, int[] brr) {
		if (arr.length != brr.length)
			return false;

		for (int i = 0; i < arr.length; i++) {
			if (arr[i] != brr[i])
				return false;
		}
		return true;
	}

	public static void main(String[] args) {

		int[] arr = { 10, 20, 30, 40, 50 };
//		int[] brr = { 10, 20, 30, 40, 50 };
		int[] brr = { 30, 10, 20, 50, 40 };
		
		System.out.println(Arrays.equals(arr, brr));

//		boolean res = comapreTWOarrays(arr, brr);
//		System.out.println(res);

//		if (res) {
//			System.out.println("Arrays are equal");
//		} 
//		else {
//
//			System.out.println("Arrays are not equal");
//		}

	}

}
