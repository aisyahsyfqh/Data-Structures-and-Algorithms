/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class LinkListTest {
    public static void main(String[] args) {
        LinkList list = new LinkList();
        list.addFirst(1,1.01);
        list.printList();
        list.addFirst(2,2.02);
        list.printList();
        list.addFirst(3,3.03);
        list.printList();
        list.addFirst(4,4.04);
        list.printList();
        list.addFirst(5,5.05);
        list.printList();
        while(!list.isEmpty()){
            Node deleteLink = list.deleteFirst();
            System.out.print("deleted: ");
            deleteLink.printNode();
            System.out.println(" ");
        }
        list.printList();
        }
    }
    