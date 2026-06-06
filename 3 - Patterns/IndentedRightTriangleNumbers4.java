package com.pattern;

public class IndentedRightTriangleNumbers4 {
	public static void main(String[] args) {
		int rows = 5; // 3
for (int i = 1; i <= rows; i++) {
for (int k = 1; k <= rows - i; k++) {
System.out.print(" " + " ");
}
for (int j = rows + 1 - i; j <= rows; j++) {
System.out.print(j + " ");
}
System.out.println();
}
	}
}
