/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name: NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB 
// PROGRAM: SMSK(KMA)
// COURSE: CSF3104
// LAB: CSF3104
// DATE: 17/11/25

public class LinkedListQueue {

    Node front;
    Node rear;

    public LinkedListQueue() {
        front = null;
        rear = null;
    }

    private class Node {
        int i;
        Node next;

        Node(int i) {
            this.i = i;
        }

        public void displayData() {
            System.out.println("i = " + i);
        }
    }

    private void insertLast(int i) {
        Node newNode = new Node(i);

        if (isEmpty()) {
            front = newNode;
        } else {
            rear.next = newNode;
        }

        rear = newNode;
    }

    private int removeFirst() {
        int temp = front.i;
        if (front.next == null) {
            rear = null;
        }

        front = front.next;
        return temp;
    }

    public void displayList() {
        Node current = front;
        while (current != null) {
            current.displayData();
            current = current.next;
        }
    }

    public int nodeData() {
        return front.i;
    }

    public boolean isEmpty() {
        return front == null;
    }

    public void insert(int item) {
        insertLast(item);
    }
    
    public int remove() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty.");
        }
        return removeFirst();
    }

    public int peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty.");
        }
        return nodeData();
    }

}