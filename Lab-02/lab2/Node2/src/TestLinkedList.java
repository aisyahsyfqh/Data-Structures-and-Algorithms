/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


/**
 *
 * @author ASUS
 */
public class TestLinkedList {

    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        list.addFirst(new Node('e', null));
        list.addFirst(new Node('d', null));
        list.addFirst(new Node('c', null));
        list.addFirst(new Node('b', null));
        list.addFirst(new Node('a', null));

        System.out.print("All elements in linked list:\n");
        list.printList();
        System.out.println("");

        list.removeLast();
        System.out.print("List after remove last value:\n");
        list.printList();
        System.out.println("");

        list.add(2, new Node('f', null));
        System.out.print("List after 'f' at the position: \n");
        list.printList();
        System.out.println("");

        list.addLast(new Node('g', null));
        System.out.print("List after 'g' at the last position:\n");
        list.printList();
        System.out.println("");

        list.removeFirst();
        System.out.print("List after first element delete:\n");
        list.printList();
        System.out.println("");

        list.reverse();
        System.out.print("Latest list after reversing the element in the list: \n");
        list.printList();
        System.out.println();
    }
}
