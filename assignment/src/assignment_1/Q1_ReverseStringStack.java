package assignment_1;

import java.util.Stack;

public class Q1_ReverseStringStack {

    // Question 1: Reverse a string using Stack
    public static String reverseString(String str) {
        Stack<Character> stack = new Stack<>();

        for (char c : str.toCharArray()) {
            stack.push(c);
        }

        StringBuilder reversed = new StringBuilder();
        while (!stack.isEmpty()) {
            reversed.append(stack.pop());
        }

        return reversed.toString();
    }

    public static void main(String[] args) {
        System.out.println(reverseString("DataStructures"));
    }
}

