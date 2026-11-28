/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

// Name: Nor Aisyah Syafiqah binti Mohd Zahib
// Program: SM Sains Computer (Perkomputeran MudahAlih)
// Course: CSF3104
// Lab: 3
// Date: 3/11/2025

import java.util.Scanner;

public class Decimal2Binary {
    public static void main(String[] args) {
        IntStack s = new IntStack(25); // a
        int decNumber; // b
        Scanner scanInput = new Scanner(System.in); // c

        System.out.print("Enter a decimal number: ");
        decNumber = scanInput.nextInt(); // d

        boolean stop = false; // e

        while (!stop) { //f
            if (!s.isFull()) {
                s.push(decNumber % 2); // satu
                decNumber = decNumber / 2; // wee

                if (decNumber == 0 || decNumber == 1) { // gee
                    if (!s.isFull()) {
                        s.push(decNumber);
                    }
                    stop = true;
                }
            }
            System.out.print("Binary number is: "); //6
            while (!s.isEmpty()) {
                System.out.print(s.pop());
            }
            System.out.println();
        }
    }
}
