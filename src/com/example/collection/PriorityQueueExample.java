package com.example.collection;

import java.util.PriorityQueue;

public class PriorityQueueExample {
public static void main(String[] args) {
	PriorityQueue<Integer> queue = new PriorityQueue<Integer>();
	queue.offer(40);
	queue.offer(30);
	queue.offer(10);
	queue.offer(20);
	while (!queue.isEmpty()) {
		System.out.println(queue.poll());
		
	}
}
}
