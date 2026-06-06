package com.pattern;

public class TriangleWithIndentLetters {
	public static void main(String[] args) {
		int rows = 5;
for (int i = 1; i <= 5; i++) {
for (int j = rows + 1 - i; j <= rows; j++) {
System.out.print(j + " ");
}
System.out.println();
}
	}
}
