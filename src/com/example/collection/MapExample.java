package com.example.collection;

import java.util.HashMap;
import java.util.Map;

public class MapExample {
public static void main(String[] args) {
	Map<Integer,String> map = new HashMap<Integer,String>();
	map.put(101, "Naveen");
	map.put(102, "Khushal");
	map.put(103, "Ajay");
	
	System.out.println(map);
	
	System.out.println(map.get(101));
	
}
}
