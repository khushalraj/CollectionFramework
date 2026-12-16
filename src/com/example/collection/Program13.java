package com.example.collection;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

//find common character in a string
public class Program13 {
	public static void main(String[] args) {
		String s = "hello world";
		
		Set<Character> seen = new LinkedHashSet<>();
		Set<Character> elements = new LinkedHashSet<>();

		char[] ch = s.toCharArray();

		for (char c : ch) {
			if (!seen.add(c)) {
				elements.add(c);
			}

		}
		System.out.println(elements);

	}
}
