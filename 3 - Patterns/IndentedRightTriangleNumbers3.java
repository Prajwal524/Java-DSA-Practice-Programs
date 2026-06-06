package com.pattern;

public class IndentedRightTriangleNumbers3 {
	public static void main(String[] args) {
		int rows = 5;        // 2
for (int i = 1; i <= rows; i++) {
for (int k = 1; k <= rows - i; k++) {
System.out.print(" " + " ");
}
for (int j = rows; j >= rows +1 - i; j--) {
System.out.print(j + " ");
}
System.out.println();
}
	}
}
