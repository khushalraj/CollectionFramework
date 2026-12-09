package com.example.collection;

import java.util.Stack;

//reverse a string using stack
public class Program7 {

	public static String reverse(String s) {

		Stack<Character> stack = new Stack<Character>();
		for (char ch : s.toCharArray()) {
			stack.push(ch);
		}
		StringBuilder result = new StringBuilder();
		while (!stack.isEmpty()) {
              result.append(stack.pop());
		}
              return result.toString();
	}

	public static void main(String[] args) {
		System.out.println(reverse("hello"));
	}
}
