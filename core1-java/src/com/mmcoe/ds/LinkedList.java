package com.mmcoe.ds;

public class LinkedList {

    private class Node {
        private int data;
        public Node next;

        public Node(int data) {
            this.data = data;
        }

        public int getData() {
            return data;
        }
    }

    private Node head, last;

    public void add(int data) {

        Node n = new Node(data);

        if (head == null) {
            head = n;
        } else {
            last.next = n;
        }

        last = n;
    }

    public void insert(int idx, int data) {

        Node n = new Node(data);

        // Insert at beginning
        if (idx == 0) {
            n.next = head;
            head = n;

            if (last == null) {
                last = n;
            }
            return;
        }

        Node temp = head;

        for (int i = 0; i < idx - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) {
            System.out.println("Invalid Index");
            return;
        }

        n.next = temp.next;
        temp.next = n;

        if (n.next == null) {
            last = n;
        }
    }
    
    
    public void remove(int idx) {

        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (idx == 0) {
            head = head.next;

            if (head == null) {
                last = null;
            }
            return;
        }

        Node temp = head;

        for (int i = 0; i < idx - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null || temp.next == null) {
            System.out.println("Invalid Index");
            return;
        }

        if (temp.next == last) {
            last = temp;
        }

        temp.next = temp.next.next;
    }

    public void print() {

        Node temp = head;

        while (temp != null) {
            System.out.print(temp.getData() + " ");
            temp = temp.next;
        }
    }
}