/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 5
// Date : 8/12
public class PriorityQueueExperiment {

    public static void main(String[] args) {
        MyPriorityQueue pq = new MyPriorityQueue();

        pq.enqueue(5);
        pq.enqueue(2);
        pq.enqueue(8);
        pq.enqueue(1);
        pq.enqueue(10);
        pq.enqueue(3);
        pq.enqueue(7);

        System.out.println("Queue elements (peek first element = highest priority): " + pq.peek());
        System.out.println("Queue size: " + pq.size());
        System.out.println("Does queue contain 3? " + pq.contains(3));
        System.out.println("Does queue contain 9? " + pq.contains(9));
    }
}
