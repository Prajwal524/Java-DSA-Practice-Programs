package com.Strings;

public class LongestPalindromicSubString {

	public static String reverse(String s) {
		String res = "";

		for (int i = 0; i < s.length(); i++) {
			res = s.charAt(i) + res;
		}
		return res;

	}

	public static void main(String[] args) {

		String s = "malayalam";
		int maxLength = 0;
		String lonStr = " ";

		for (int i = 0; i < s.length(); i++) {
			String res = "";

			for (int j = i; j < s.length(); j++) {
				res += s.charAt(j);

				if (res.equals(reverse(res))) {
					if (res.length() > lonStr.length()) {
						lonStr = res;
					}
				}
			}
		}
		System.out.println(lonStr);
		System.out.println(lonStr.length());
	}

}
