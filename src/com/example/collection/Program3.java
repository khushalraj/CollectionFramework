package com.example.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Program3 {
	public static void main(String[] args) {
		Collection c1 = new ArrayList();
		c1.add(34);
		c1.add(68);
		c1.add(678.67);
		c1.add("Mohan");
		c1.add(68);
		System.out.println(c1);
		c1.remove(68);
		System.out.println(c1);
		c1.remove(70);
		System.out.println(c1);
		c1.removeAll(c1);
		System.out.println(c1);
		System.out.println("Size is : " + c1.size());
		System.out.println(c1.isEmpty());
		Object[] x = c1.toArray();
		for (int i = 0; i < x.length; i++) {
			System.out.println((Integer) x[i] + 10);
		}
		
	}
}
