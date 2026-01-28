package assignment_1;

class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class Q5_ConcatenateLists {

    static Node concatenate(Node head1, Node head2) {
        if (head1 == null) return head2;

        Node temp = head1;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = head2;
        return head1;
    }
}

