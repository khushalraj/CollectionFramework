package com.example.collection;

import java.util.Map;
import java.util.TreeMap;

public class TreeMapExample {
public static void main(String[] args) {
	Map<Integer,String> map = new TreeMap<Integer,String>();
	map.put(101,"Khushal");
	map.put(109, "Naveen");
	map.put(108, "Shubham");
	map.put(101, "Harshal");
	map.put(110, "Shekhar");
	
	System.out.println(map);
}
}
