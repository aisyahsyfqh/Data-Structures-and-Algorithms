/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class LinkList {

    private Node first;

    public LinkList() {
        first = null;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public void addFirst(int d1, double d2) {
        Node node = new Node(d1, d2);
        node.next = first;
        first = node;
    }

    public Node deleteFirst() {
        Node temp = first;
        first = first.next;
        return temp;
    }
    public void printList(){
        Node currentNode = first;
        System.out.print("List: ");
        while (currentNode!= null){
            currentNode.printNode();
            currentNode = currentNode.next;
        }
        System.out.println(" ");
    }
}

