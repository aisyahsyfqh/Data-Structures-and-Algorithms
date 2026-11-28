/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author ASUS
 */
public class Node {

    public int data1;
    public double data2;
    Node next;

    public Node(int d1, double d2) {
        data1 = d1;
        data2 = d2;
        next = null;
    }

    public void printNode() {
        System.out.print("{" + data1 + ", " + data2 + "}");
    }
}
   
