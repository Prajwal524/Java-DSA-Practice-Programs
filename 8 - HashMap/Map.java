package com.MapConcepts;

import java.util.HashMap;

public class Map {

	public static void main(String[] args) {

		int[] arr = { 10, 20, 10, 20, 30, 40 };

		HashMap<Integer, Integer> hmap = new HashMap<>();

		for (int key : arr) {
			if (hmap.containsKey(key)) {
				hmap.put(key, hmap.get(key) + 1);
			} 
			else {
				hmap.put(key, 1);
			}
		}

		for (int key : hmap.keySet()) {
			System.out.println(key + " : " + hmap.get(key));
		}

		System.out.println(hmap);
	}
}