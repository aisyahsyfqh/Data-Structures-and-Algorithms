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
public class Bin2Dec {

    public static void main(String[] args) {
        Scanner scanInput = new Scanner(System.in);
        IntStack s = new IntStack(25);
        int answer = 0;

        System.out.print("Enter a binary number: ");  // 1
        String binary = scanInput.nextLine();

        boolean valid = true; // 2
        for (int i = 0; i < binary.length(); i++) {
            char ch = binary.charAt(i);
            if (ch != '0' && ch != '1') {
                valid = false;
                break;
            }
        }

        if (valid) {  // 3
            for (int i = 0; i < binary.length(); i++) {
                s.push(binary.charAt(i) - '0'); 
            }
        } else {
            System.out.println("Error: Input must contain only 0 and 1!");
            return; 
        }

        int l = s.length(); // 4

        while (!s.isEmpty()) { // 5
            int t = s.length();
            int v = s.pop();
            answer = answer + (int) (Math.pow(2, (l - t)) * v);
        }
        
        System.out.println("Decimal number is: " + answer); // Step 6
    }
}
