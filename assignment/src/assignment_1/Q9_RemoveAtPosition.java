package assignment_1;

public class Q9_RemoveAtPosition {

    static Node removeAtPosition(Node head, int position) {
        if (head == null || position == 1)
            return head.next;

        Node temp = head;
        for (int i = 1; i < position - 1; i++) {
            temp = temp.next;
        }

        temp.next = temp.next.next;
        return head;
    }
}

