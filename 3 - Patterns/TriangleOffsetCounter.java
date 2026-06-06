package com.pattern;

public class TriangleOffsetCounter {
	public static void main(String[] args) {
		for (int i = rows - 1; i >= 1; i--) {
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
