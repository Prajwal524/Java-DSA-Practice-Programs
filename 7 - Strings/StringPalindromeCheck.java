package com.Strings;

public class StringPalindromeCheck {

	public static void main(String[] args) {

		String s = "hello";
		String res = " ";

		for (int i = s.length() - 1; i >= 0; i--) {
			res += s.charAt(i);
		}
		System.out.println(res);

		if (s.equals(res)) {
			System.out.println("Palindrome");
		} 
		else {
			System.out.println("Not Palindrome");
		}

	}

}
