/*class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

public class Main {
    static void printList(Node head) {
        Node p = head;
        while (p != null) {
            System.out.println(p.data);
            p = p.next;
        }
    }

    public static void main(String[] args) {

        Node head = new Node(10);
        Node second = new Node(20);
        Node third = new Node(30);
        head.next = second;
        second.next = third;
        printList(head);
    }
}/*/
class Node {
    int data;
    Node next;

    Node(int d) {
        data = d;
        next = null;
    }
}

public class Main {

    // إضافة في البداية
    static Node push(Node head, int newData) {
        Node newNode = new Node(newData);
        newNode.next = head;
        return newNode;
    }

    // إضافة بعد عقدة محددة
    static void insertAfter(Node prevNode, int newData) {
        if (prevNode == null) {
            System.out.println("the given previous node can not be null");
            return;
        }
        Node newNode = new Node(newData);
        newNode.next = prevNode.next;
        prevNode.next = newNode;
    }

    // إضافة في النهاية
    static Node append(Node head, int newData) {
        Node newNode = new Node(newData);
        if (head == null) {
            return newNode;
        }
        Node last = head;
        while (last.next != null) {
            last = last.next;
        }
        last.next = newNode;
        return head;
    }

    // بحث تكراري
    static boolean searchIterative(Node head, int x) {
        Node current = head;
        while (current != null) {
            if (current.data == x) return true;
            current = current.next;
        }
        return false;
    }

    // بحث عودي
    static boolean searchRecursive(Node head, int x) {
        if (head == null) return false;
        if (head.data == x) return true;
        return searchRecursive(head.next, x);
    }

    // حذف عقدة
    static Node deleteNode(Node head, int key) {
        Node temp = head, prev = null;

        if (temp == null) return null;

        if (temp.data == key) {
            return temp.next;
        }

        while (temp != null && temp.data != key) {
            prev = temp;
            temp = temp.next;
        }

        if (temp == null) return head;

        prev.next = temp.next;
        return head;
    }

    // طباعة القائمة
    static void printList(Node head) {
        Node p = head;
        while (p != null) {
            System.out.print(p.data + " ");
            p = p.next;
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Node head = null;

        head = append(head, 10);
        head = push(head, 7);
        head = push(head, 4);
        insertAfter(head.next, 6);
        head = append(head, 20);

        System.out.print("List: ");
        printList(head);

        System.out.println("Search Iterative (6): " + searchIterative(head, 6));
        System.out.println("Search Recursive (99): " + searchRecursive(head, 99));

        head = deleteNode(head, 7);
        System.out.print("After delete 7: ");
        printList(head);
    }
}

