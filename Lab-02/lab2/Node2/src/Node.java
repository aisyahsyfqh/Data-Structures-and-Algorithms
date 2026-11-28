/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author ASUS
 */
public class Node {
    char element;
    Node next;
    
    public Node (char e, Node nxt){
        this.element = e;
        this.next = nxt;
    }
    public void setnext(Node nxt){
        this.next = nxt;
    }
    public Node getNext(){
        return this.next;
    }
    public void printNode(){
        System.out.print("{" + element + "}");
    }
    
}
