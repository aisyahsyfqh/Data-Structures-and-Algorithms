/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 4
// Date : 10/11

public class QueueExperiment {
    public static void main(String[] args) {
            CircularQueue<String> circularQueue = new CircularQueue(8);

            circularQueue.enqueue("Itizam");
            circularQueue.enqueue("tekad");
            circularQueue.enqueue("rajin");
            circularQueue.enqueue("usaha");
            circularQueue.enqueue("berjaya");
            circularQueue.enqueue("konsisten");
            circularQueue.enqueue("yakin");
            circularQueue.enqueue("tabah");

            System.out.println("Full Circular Queue: " + circularQueue);

            System.out.print("Dequeued following element from circular queue: ");
            System.out.println(circularQueue.dequeue() + " ");

            circularQueue.enqueue("kuat");

            System.out.println("After enqueueing circular queue with element having value kuat:");
            System.out.println(circularQueue);
        }
    }
