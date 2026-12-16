package com.example.collection;

import java.util.HashSet;
import java.util.Set;

//find pair with given sum
public class Program14 {
	public static void main(String[] args) {
		int arr[] = { 2, 7, 11, 15, 3, 6 };
		int target = 9;

		Set<Integer> seen = new HashSet<>();
		for (int num : arr) {
			int compliment = target - num;
			if (seen.contains(compliment)) {
				System.out.println("Pair : " + compliment + " , " + num);
			}
			seen.add(num);
		}

	}
}
