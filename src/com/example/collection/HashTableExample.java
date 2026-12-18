package com.example.collection;

import java.util.Hashtable;
import java.util.Map;
import java.util.TreeMap;

public class HashTableExample {
public static void main(String[] args) {
	Map<Integer,String> map = new Hashtable<Integer,String>();
	map.put(101, "khushal");
	map.put(102, "mayur");
	//map.put(103, null);
	
	System.out.println(map);
}
}
