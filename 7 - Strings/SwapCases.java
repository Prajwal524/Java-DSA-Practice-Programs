package com.Strings;

public class SwapCases {
		
		public static String swapCases(String s) {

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
					int new_asci = ch + 32;
					char new_ch = (char) (new_asci);
					res += new_ch;
				}
			}
			return res;
		}

		public static void main(String[] args) {

			String s = "AbCDe";
			System.out.println(swapCases(s));
		}
	}

