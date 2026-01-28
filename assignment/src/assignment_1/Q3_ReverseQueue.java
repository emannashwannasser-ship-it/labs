package assignment_1;

import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class Q3_ReverseQueue {

    // Question 3: Reverse queue elements
    public static void reverseQueue(Queue<Integer> queue) {
        Stack<Integer> stack = new Stack<>();

        while (!queue.isEmpty()) {
            stack.push(queue.poll());
        }

        while (!stack.isEmpty()) {
            queue.add(stack.pop());
        }
    }
}
