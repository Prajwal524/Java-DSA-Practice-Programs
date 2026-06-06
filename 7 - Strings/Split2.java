package com.Strings;

import java.util.Arrays;

public class Split2 {

	public static String reverse(String s) {

		String res = " ";

		for (int i = 0; i < s.length(); i++) {
			res = s.charAt(i) + res;
		}
		return res;

	}

	public static String[] reverseString(String[] s) {
		for (int i = 0; i < s.length; i++) {
			s[i] = reverse(s[i]);
		}
		return s;
	}

	public static void main(String[] args) {
		String s = "dhee coding lab";
		String[] arr = s.split(" ");
		for (int i = 0 ; i < arr.length; i++) {
			System.out.print(arr[i]+" ");

		}
	}

}
