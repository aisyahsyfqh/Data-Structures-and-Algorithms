/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
// Name : NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB
// Program: SMSK with KMA
// Course : CSF3104
// Lab : 5
// Date : 8/12
import java.util.NoSuchElementException;

public class MyPriorityQueue {

    private int[] innerArray;
    private int size;

    public MyPriorityQueue() {
        this.innerArray = new int[10];
        size = 0;
    }

    public void enqueue(int x) {
        // If it is empty, insert in front
        if (size == 0) {
            innerArray[0] = x;
            size++;
            return;
        }

        // If full, we'll have to double the array
        if (size == innerArray.length) {
            doubleArray();
        }

        // Looping through to find correct position
        int temp = x;
        for (int i = 0; i < size; i++) {
            // If priority is higher (smaller value), we shift
            if (x < innerArray[i]) {
                int next;
                temp = innerArray[i];
                innerArray[i] = x;

                // Shifting the rest
                while (i < size - 1) {
                    next = innerArray[i + 1];
                    innerArray[i + 1] = temp;
                    temp = next;
                    i++;
                }
                break;
            }
        }

        // Place the element at the end if needed
        innerArray[size] = temp;
        size++;
    }

    public int peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("The queue is empty");
        }
        return innerArray[0];
    }

    public boolean contains(int x) {
        if (isEmpty()) {
            return false;
        }

        for (int i = 0; i < size; i++) {
            if (innerArray[i] == x) {
                return true;
            }
        }
        return false;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void doubleArray() {
        int[] newArr = new int[innerArray.length * 2];
        for (int i = 0; i < innerArray.length; i++) {
            newArr[i] = innerArray[i];
        }
        innerArray = newArr;
    }

}
