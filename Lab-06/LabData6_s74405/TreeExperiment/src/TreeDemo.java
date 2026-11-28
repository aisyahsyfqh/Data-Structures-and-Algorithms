/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 4
// Date : 1/12

public class TreeDemo {

    public static void main(String[] args) {

        Node<String> root = new Node<>("root");

        Node<String> node1 = root.addChild(new Node<>("node 1"));

        Node<String> node11 = node1.addChild(new Node<>("node 11"));
        Node<String> node111 = node11.addChild(new Node<>("node 111"));
        Node<String> node112 = node11.addChild(new Node<>("node 112"));

        Node<String> node12 = node1.addChild(new Node<>("node 12"));

        Node<String> node2 = root.addChild(new Node<>("node 2"));

        Node<String> node21 = node2.addChild(new Node<>("node 21"));
        Node<String> node22 = node2.addChild(new Node<>("node 22"));
        Node<String> node23 = node2.addChild(new Node<>("node 23"));

        root.print(" ");
    }
}
