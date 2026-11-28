/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dequedemo;
import java.util.ArrayDeque;
import java.util.Deque;

// Name: NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB 
// PROGRAM: SMSK(KMA)
// COURSE: CSF3104
// LAB: CSF3104
// DATE: 17/11/25

public class DequeDemo {
    public static void main(String[] args) {
        Deque<String> deque = new ArrayDeque<String>();
        deque.offer("Struktur");
        deque.offer("Data");
        deque.add("Dan");
        deque.offerFirst("Algoritma");
        System.out.println("After offerFirst Traversal...");
        for (String s : deque) {
            System.out.println(s);
        }

        deque.pollLast();
        System.out.println("After pollLast() Traversal...");
        for (String s : deque) {
            System.out.println(s);
        }
    }
}
