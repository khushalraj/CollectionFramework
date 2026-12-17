package com.example.collection;

import java.util.LinkedList;
import java.util.Queue;

public class RecentCounter {
	
	Queue<Integer> queue;
	
	public RecentCounter() {
		queue = new LinkedList<Integer>();
	}
	
	public int ping(int t)
	{
		queue.offer(t);
		while(queue.peek() < t - 3000)
		{
				queue.poll();
		}
		return queue.size();
	}
	
public static void main(String[] args) {
	RecentCounter r = new RecentCounter();
	System.out.println(r.ping(3002));
	System.out.println(r.ping(3001));
}
}
