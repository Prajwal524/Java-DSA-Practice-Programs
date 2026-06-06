package com.pattern;

public class IndentedRightTriangleNumbers2 {
	public static void main(String[] args) {
		int rows = 5;        // 1
for (int i = 1; i <= rows; i++) {
for (int k = 1; k <= rows - i; k++) {
System.out.print(" " + " ");
}
for (int j = 1; j <= i; j++) {
System.out.print(j + " ");
}
System.out.println();
}
	}
}
