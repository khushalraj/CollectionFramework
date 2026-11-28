package com.example.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Program1 {
public static void main(String[] args) {
	Collection c1 = new ArrayList();
	System.out.println(c1);
	c1.add(34);
	c1.add(68);
	c1.add(678.67);
	c1.add("Khushal");
	System.out.println(c1);
}
}
