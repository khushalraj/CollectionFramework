package com.example.collection;

import java.util.ArrayList;
import java.util.List;

//find pprime number in a list
public class Program6 {
	public static void main(String[] args) {
		List<Integer> li = new ArrayList();
		li.add(12);
		li.add(17);
		li.add(34);
		li.add(57);
		li.add(97);
		li.add(119);
		li.add(71);
		List l2 = new ArrayList();
		for (int i = 0; i < li.size(); i++) {
			if (checkPrime((Integer) li.get(i))) {
				l2.add(li.get(i));
			}
		}
		System.out.println("The prime number are " + l2);

	}

	public static boolean checkPrime(int n) {
		int factor = 0;
		for (int i = 2; i <= n / 2; i++) {
			if (n % i == 0) {
				factor++;
			}
		}
		if (factor == 0)
			return true;
		else
			return false;
	}
}
