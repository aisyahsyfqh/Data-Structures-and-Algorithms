/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 4
// Date : 1/12

package doubletypetreedemo;
import java.util.ArrayList;

public class DoubleNode {
    double data;
    ArrayList<DoubleNode> children;

    public DoubleNode(double data) {
        this.data = data;
        this.children = new ArrayList<>();
    }

    public void addChild(DoubleNode child) {
        children.add(child);
    }
}