/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Name: NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB 
// PROGRAM: SMSK(KMA)
// COURSE: CSF3104
// LAB: CSF3104
// DATE: 17/11/25

public class LinkedListQueueTest {
    public static void main(String[] args) {

        LinkedListQueue queue = new LinkedListQueue();

        queue.insert(2);
        queue.insert(1);
        queue.insert(0);
        queue.insert(3);
        queue.insert(0);

        System.out.println("-- Displaying Queue data--");
        queue.displayList();

        System.out.println("Item peeked- " + queue.peek());

        System.out.println("-- Removing Queue elements--");
        System.out.println("Item removed- " + queue.remove());
        System.out.println("Item removed- " + queue.remove());
    }
}
