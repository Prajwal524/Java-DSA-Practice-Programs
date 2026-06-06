package com.Strings;

public class ToUpperCase {
	
	public static String toUpperCase1(String s) {

		String res = " ";
		for (int i = 0; i < s.length(); i++) {
			char ch = s.charAt(i);

			if (ch >= 97 && ch <= 122) {
				int new_asci = ch - 32;
				char new_ch = (char) (new_asci);
				res += new_ch;
			} 
			else 
			{
				res += ch;
			}
		}
		return res;
	}

	public static void main(String[] args) {

		String s = "Prajwal Y";
		System.out.println(toUpperCase1(s));
	}
}
