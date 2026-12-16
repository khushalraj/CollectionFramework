package com.example.collection;
//remove duplicates from an array
import java.util.HashSet;
import java.util.Set;

public class Program11 {
public static void main(String[] args) {
	int arr[] = {10,20,1,4,5,1,2,20};
	Set<Integer> elements = new HashSet<>();
	
	for(int num : arr)
	{
	     elements.add(num);
	}
	System.out.println(elements);
}
}
