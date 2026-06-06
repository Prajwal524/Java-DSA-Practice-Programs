package com.Strings;

public class Anagram {

	public static String tolowercase(String s) {

		String res = "";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);
			res += ch;
		}
		return res;
	}

	public static char[] TocharArray(String a) {

		char[] charArray = new char[a.length()];

		for (int i = 0; i < a.length(); i++) {
			charArray[i] += a.charAt(i);
		}
		return charArray;
	}
	
	public static char[] CharArraysort(char[] arr) {

		for (int i = 0; i < arr.length; i++) {
			for (int j = 0; j < arr.length - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					char temp = (char)arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
		}
		return arr;
	}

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

		String a = "listen";
		String b = "listen";

		String low_a = tolowercase(a);
		String low_b = tolowercase(b);
		
		char [] low_arr = TocharArray(low_a);
		char [] low_brr = TocharArray(low_b);
		
		char [] sorted_low_arr = CharArraysort(low_arr);
		char [] sorted_low_brr = CharArraysort(low_brr);
		
		System.out.println(comparetwoCharArray(sorted_low_arr, sorted_low_brr));
		
		

	}

}
