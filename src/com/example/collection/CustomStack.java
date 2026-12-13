package com.example.collection;

class CustomStack {
	private int[] arr;
	private int top;
	private int capacity;

	public CustomStack(int capacity) {
		this.capacity = capacity;
		arr = new int[capacity];
		top = -1;
	}

	public synchronized void push(int value) {
		if (top == capacity - 1) {
			throw new RuntimeException("Stack Overflow");
		}
		arr[++top] = value;
	}

	public synchronized int pop() {
		if (top == -1) {
			throw new RuntimeException("Stack Underflow");
		}
		return arr[top--];
	}

	public synchronized int peek() {
		if (top == -1) {
			throw new RuntimeException("Stack is empty");
		}
		return arr[top];
	}

	public synchronized boolean isEmpty() {
		return top == -1;
	}

	public static void main(String[] args) {

	}
}
