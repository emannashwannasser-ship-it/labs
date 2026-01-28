package assignment_1;

public class Q15_SearchCircular {

    static int search(Node head, int key) {
        Node temp = head;
        int pos = 1;

        do {
            if (temp.data == key)
                return pos;
            temp = temp.next;
            pos++;
        } while (temp != head);

        return -1;
    }
}

