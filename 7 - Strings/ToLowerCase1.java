package com.Strings;

public class ToLowerCase1 {
		
		public static String toLowerCase1(String s) {

			String res = " ";
			for (int i = 0; i < s.length(); i++) {
				char ch = s.charAt(i);

				if (ch >= 97 && ch <= 122) {
					res += ch;
				} 
				else 
				{
					int new_asci = ch + 32;
					char new_ch = (char) (new_asci);
					res += new_ch;
				}
			}
			return res;
		}

		public static void main(String[] args) {

			String s = "Prajwal";
			System.out.println(toLowerCase1(s));
		}
	}

