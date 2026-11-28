/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author ASUS
 */
public class MyLinkedList {

    Node head;
    Node tail;

    public MyLinkedList() {
        head = null;
        tail = null;
    }

    public boolean isEmpty() {
        return head == null;

    }

    public void addFirst(Node e) {
        if (isEmpty()) {
            head = tail = e;
        } else {
            e.next = head;
            head = e;
        }
    }

    public void addLast(Node e) {
        if (isEmpty()) {
            head = tail = e;
        } else {
            tail.next = e;
            tail = e;
        }
    }

public void add(int index, Node e) {
    if (index == 0) {
        addFirst(e);
    } else {
        Node current = head;
        for (int i = 0; i < index - 1 && current != null; i++) {
            current = current.next;
        }
        if (current != null) {
            e.next = current.next;
            current.next = e;   //
            if (e.next == null) {
                tail = e;
            }
        }
    }
    }

    public Node removeFirst() {
        if (isEmpty()) {
            return null;
        }
        Node temp = head;
        head = head.next;
        if (head == null) {
            tail = null;
        }
        return temp;
    }

    public Node removeLast() {
        if (isEmpty()) {
            return null;
        }
        if (head == tail) {
            Node temp = head;
            head = tail = null;
            return temp;
        }
        Node current = head;
        while (current.next != tail) {
            current = current.next;
        }
        Node temp = tail;
        tail = current;
        tail.next = null;
        return temp;
    }

    public void printList() {
        Node currentNode = head;
        System.out.print("List: ");
        while (currentNode != null) {
            currentNode.printNode();
            currentNode = currentNode.next;
        }
        System.out.print("");
    }

    public void reverse() {
        Node prev = null;
        Node current = head;
        tail= head;
        while (current != null){
        Node nextNode=current.next;
        current.next=prev;
        prev=current;
        current=nextNode;
    }
        head=prev;
    }
}