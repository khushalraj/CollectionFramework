package com.example.collection;

import java.util.HashSet;
import java.util.Set;

//find sub array with zero sum
public class Program15 {
	public static void main(String[] args) {
		int[] arr = { 4, 2, -3, 1, 6 };
		int prefixSum = 0;
	    Set<Integer> set = new HashSet<Integer>();
	    boolean found = false;
	    for(int num : arr)
	    {
	    	prefixSum+= num;
	    	if(prefixSum == 0 || set.add(prefixSum))
	    	{
	    		found = true;
	    		break;
	    	}
	    	set.add(num);
	    }
	    if(found)
	    {
	    	System.out.println("sub array with zero sum exist");
	    }
	    else
	    {
	    	System.out.println("sub array with zero sum not existb");
	    }
	}
}
