package com.example.collection;

import java.util.HashSet;
import java.util.Set;

public class Program9 {
	public static void main(String[] args) {
		Set<Integer> numbers = new HashSet<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		System.out.println(numbers);
		numbers.remove(30);
		System.out.println(numbers);
		System.out.println(numbers.size());
		System.out.println(numbers.isEmpty());
		numbers.clear();
		System.out.println(numbers);

	}
}
