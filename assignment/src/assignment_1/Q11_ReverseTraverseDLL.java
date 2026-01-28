package assignment_1;

class DNode {
    int data;
    DNode next, prev;

    DNode(int data) {
        this.data = data;
    }
}

public class Q11_ReverseTraverseDLL {

    static void reverseTraverse(DNode head) {
        DNode temp = head;
        while (temp.next != null)
            temp = temp.next;

        while (temp != null) {
            System.out.print(temp.data + " ");
            temp = temp.prev;
        }
    }
}
