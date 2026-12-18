package com.example.collection;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class ConcurrentHashMapExample {
public static void main(String[] args) {
	Map<Integer,String> map = new ConcurrentHashMap<Integer, String>();
	map.put(101, "Khushal");
	map.put(101, "Ajay");
	System.out.println(map);
}
}
