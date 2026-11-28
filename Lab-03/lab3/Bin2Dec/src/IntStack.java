/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name: Nor Aisyah Syafiqah binti Mohd Zahib
// Program: SM Sains Computer (Perkomputeran MudahAlih)
// Course: CSF3104
// Lab: 3
// Date: 3/11/2025

class IntStack {

    private static final int defaultSize = 10;
    private int size;
    private int top;
    private int[] stack;

    IntStack() {
        size = defaultSize;
        top = -1;
        stack = new int[defaultSize];
    }

    IntStack(int size) {
        top = -1;
        this.size = size;
        stack = new int[size];
    }

    void push(int data) {
        top++;
        stack[top] = data;
    }

    int pop() {
        int data = stack[top];
        top--;
        return data;
    }

    boolean isEmpty() {
        return (top == -1);
    }

    boolean isFull() {
        return (top == size - 1);
    }

    int length() {
        return top + 1; 
    }
}
