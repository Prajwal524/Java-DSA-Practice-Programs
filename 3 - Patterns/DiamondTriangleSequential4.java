package com.pattern;

public class DiamondTriangleSequential4 {
	public static void main(String[] args) {
		int rows = 5;
for (int i = 1; i <= rows; i++) {
for (int k = 1; k <= rows - i; k++) {
System.out.print(" " + " ");
}
for (int j = rows; j >= rows + 1 - i; j--) {
System.out.print(j + " ");
}
for (int j = rows + 2 - i; j <= rows; j++) {
System.out.print(j + " ");
}
System.out.println();
}
	}
}
