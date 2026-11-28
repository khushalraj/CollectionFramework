package com.example.collection;

import java.util.ArrayList;
import java.util.Collection;

public class Program5 {
public static void main(String[] args) {
	Collection c1 = new ArrayList();
	Collection c2 = new ArrayList();
	c1.add(41);
	c2.add(100);
	
    System.out.println(c1.equals(c2));
    System.out.println(c1.hashCode());
    System.out.println(c2.hashCode());
    
}
}
