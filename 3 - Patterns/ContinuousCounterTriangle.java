package com.pattern;

public class ContinuousCounterTriangle {
	public static void main(String[] args) {
		for (int i = rows - 1; i >= 1; i--) {
for (int k = 1; k <= rows - i; k++) {
System.out.print(" " + " ");
}
for (int j = i; j >= 1; j--) {
System.out.print(j + " ");
}
for (int j = 2; j <= i; j++) {
System.out.print(j + " ");
}
System.out.println();
}
	}
}
