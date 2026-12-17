package com.example.collection;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Program16 {
	public static void main(String[] args) {
		Queue<Integer> queue = new LinkedList<Integer>();
		queue.offer(10);
		queue.offer(20);
		queue.offer(30);
		queue.offer(40);

		Stack<Integer> stack = new Stack<Integer>();

		while (!queue.isEmpty()) {
			stack.push(queue.poll());
		}
		while (!stack.isEmpty()) {
			queue.offer(stack.pop());
		}

		System.out.println(queue);

	}

}
