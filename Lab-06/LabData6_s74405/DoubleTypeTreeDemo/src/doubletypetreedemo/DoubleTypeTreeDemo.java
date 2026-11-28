/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 4
// Date : 1/12

package doubletypetreedemo;
public class DoubleTypeTreeDemo {

    public static void main(String[] args) {
        DoubleNode root = new DoubleNode(1.0);

        DoubleNode n11 = new DoubleNode(1.1);
        DoubleNode n12 = new DoubleNode(1.2);

        root.addChild(n11);
        root.addChild(n12);

        DoubleNode n111 = new DoubleNode(1.11);
        DoubleNode n112 = new DoubleNode(1.12);

        n11.addChild(n111);
        n11.addChild(n112);

        DoubleNode n1121 = new DoubleNode(1.121);
        DoubleNode n1122 = new DoubleNode(1.122);

        n112.addChild(n1121);
        n112.addChild(n1122);

        DoubleNode n121 = new DoubleNode(1.21);
        DoubleNode n122 = new DoubleNode(1.22);

        n12.addChild(n121);
        n12.addChild(n122);

        DoubleNode n1211 = new DoubleNode(1.211);

        n121.addChild(n1211);

        DoubleNode n12111 = new DoubleNode(1.2111);
        DoubleNode n12112 = new DoubleNode(1.2112);

        n1211.addChild(n12111);
        n1211.addChild(n12112);

        printTree(root, 0);
    }

    public static void printTree(DoubleNode node, int level) {
        for (int i = 0; i < level; i++)
            System.out.print("   ");

        System.out.println(node.data);

        for (DoubleNode child : node.children) {
            printTree(child, level + 1);
        }
    }
}