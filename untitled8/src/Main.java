import java.util.LinkedList;
import java.util.List;

public class Main {
    public static class Node {
        int data;
        Node next;

        Node(int d) {
            data = d;
            next = null;
        }
    }

    static boolean search(Node head, int x) {
        if (head == null)
            return false;
        if (head.data == x)
            return true;
        return search(head.next, x);
    }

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

    static int fib(int n) {
        if (n <= 0)
            return 0;
        if (n <= 2)
            return 1;
        return fib(n - 1) + fib(n - 2);
    }

    public static void main(String[] args) {

        System.out.println(fib(10));


        LinkedList<Integer> A = new LinkedList<>();

        Node head = null;
        head = append(head, 20);
        head = append(head, 30);
        head = append(head, 60);
        System.out.println(search(head, 20));

        System.out.println(search(head, 50));
        System.out.println("************************");
        head = append(head, 50);

        System.out.println(search(head, 50));
    }
}