package assignment_1;

public class Q7_SearchSLL {

    static int search(Node head, int key) {
        int pos = 1;
        Node temp = head;

        while (temp != null) {
            if (temp.data == key)
                return pos;
            temp = temp.next;
            pos++;
        }
        return -1;
    }
}

