class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class CircularLinkedList {
    Node head;

    void print() {
        if (this.head != null) {
        Node curr = head;

        do {
            System.out.println(curr.data );
            curr = curr.next;
        } while (curr != head);
        System.out.println();
        }
    }
}

class Main {
    public static void main(String[] args) {

        CircularLinkedList cll = new CircularLinkedList();

        cll.head = new Node(10);
        cll.head.next = new Node(20);
        cll.head.next.next = new Node(30);
        cll.head.next.next.next = new Node(40);
        cll.head.next.next.next.next = cll.head;

        cll.print();
    }
}