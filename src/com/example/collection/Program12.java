package com.example.collection;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

//find intersection of two arrays
public class Program12 {
	public static void main(String[] args) {
		int arr1[] = { 1, 4, 5, 2, 9, 10 };
		int arr2[] = { 9, 8, 1, 2, 5, 4 };
		Set<Integer> elements = new HashSet<>();
		Set<Integer> intersection = new HashSet<>();
       for(int num : arr1)
       {
    	   elements.add(num);
       }
       for(int num : arr2)
       {
    	   if(elements.contains(num))
    	   {
    		   intersection.add(num);
    	   }
       }
       System.out.println(intersection);
	}
}
