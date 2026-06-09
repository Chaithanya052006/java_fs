package com.linkedlist;

public class LL {

    private Node head;
    private Node tail;
    private int size;

    private void addfirst(int value) {
        Node node = new Node(value);
        node.next = head;
        head = node;


        if (tail == null) {
            tail = head;
        }
        size++;

    }

    private void addlast(int value) {
        if (tail == null) {
            addfirst(value);
            return;
        }
        Node node = new Node(value);
        tail.next = node;
        tail = node;
        size++;
    }

    private void insert(int index, int value) {
        if (index == 0) {
            addfirst(value);
            return;
        }
        if (index == size) {
            addlast(value);
            return;
        }
        Node temp = head;
        for (int i = 0; i < index - 1; i++) {
            temp = temp.next;
        }
        Node node = new Node(value, temp.next);
        temp.next = node;
        size++;

    }

    int deletefirst() {
        if (size == 0) {
            tail = null;
            return -1;
        }
        int val = head.value;
        head = head.next;
        size--;
        return val;
    }

    int deletelast() {
        if (size <= 1) {
            return deletefirst();
        }
        int val = tail.value;
        Node secondlast = get(size - 2);
        tail = secondlast;
        tail.next = null;
        return val;
    }

    Node get(int index) {
        Node temp = head;
        for (int i = 0; i < index; i++) {
            temp = temp.next;
        }
        return temp;


    }
    int deleteatanywhere(int index)
    {
        if(index==0)
        {
            deletefirst();
        }
        if(index==size-1)
        {
            deletelast();
        }

        Node prev= get(index-1);
        int val=prev.next.value;
        prev.next=prev.next.next;
        size--;
        return val;

    }

    void display() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.value + "->");
            temp = temp.next;
        }
        System.out.print("End");
    }






    private class Node {
        private int value;
        private Node next;

        public Node(int value) {
            this.value = value;
        }

        public Node(int value, Node next) {
            this.value = value;
            this.next = next;
        }
    }


    static void main(String[] args) {
        LL ll=new LL();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addfirst(4);
        ll.display();
        System.out.println("");

        ll.addlast(5);
        ll.addlast(6);
        ll.addlast(7);
        ll.display();
        System.out.println("");
        System.out.println(ll.size);
        ll.insert(2,80);
        ll.display();
        System.out.println(ll.deletefirst());;
        ll.display();
        System.out.println("");
        ll.deletelast();
        ll.display();
        System.out.println("");

        System.out.println(ll.deleteatanywhere(3));
        ll.display();



    }

}
