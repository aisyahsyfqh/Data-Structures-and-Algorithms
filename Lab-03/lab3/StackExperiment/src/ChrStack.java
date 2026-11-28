/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name: Nor Aisyah Syafiqah binti Mohd Zahib
// Program: SM Sains Computer (Perkomputeran MudahAlih)
// Course: CSF3104
// Lab: 3
// Date: 3/11/2025

class ChrStack {

    private static final int defaultSize = 10;
    private int size;
    private int top;
    private char[] stack;

    ChrStack() {
        size = defaultSize;
        top = -1;
        stack = new char[defaultSize];

    }

    ChrStack(int size) {
        top = -1;
        this.size = size;
        stack = new char[size];
    }

    void push(char data) {
        top++;
        stack[top] = data;

    }

    char pop() {
        char data = stack[top];
        top--;
        return data;

    }

    boolean isEmpty() {
        return (top == -1);
    }

    boolean isFull() {
        return (top == size - 1);

    }

    int lenght() {
        return top;
    }

}
