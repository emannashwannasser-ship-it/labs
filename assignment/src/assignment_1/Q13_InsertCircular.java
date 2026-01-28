package assignment_1;

public class Q13_InsertCircular {

    static Node insertAtPosition(Node head, int data, int pos) {
        Node newNode = new Node(data);

        if (pos == 1) {
            Node temp = head;
            while (temp.next != head)
                temp = temp.next;

            temp.next = newNode;
            newNode.next = head;
            return newNode;
        }

        Node temp = head;
        for (int i = 1; i < pos - 1; i++)
            temp = temp.next;

        newNode.next = temp.next;
        temp.next = newNode;
        return head;
    }
}
