package com.example.collection;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;

public class LinkedMapExample {
public static void main(String[] args) {
	Map<Integer,String> map = new LinkedHashMap<Integer,String>();
	map.put(101, "Naveen");
	map.put(102, "Rahul");
	map.put(103, "Amol");
	map.put(103,"Amol");
	map.put(null, null);
	map.put(106, null);
	System.out.println(map);
}
}
