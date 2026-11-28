
// Name: Nor Aisyah Syafiqah binti Mohd Zahib
// Program: SM Sains Computer (Perkomputeran MudahAlih)
// Course: CSF3104
// Lab: 3
// Date: 3/11/2025

import java.io.IOException;
public class StackExperiment {

    public static void main(String[] args) throws IOException {
        ChrStack s = new ChrStack(100);
        char ch;

        System.out.println("Please enter your name: ");

        while ((ch = (char) System.in.read()) != '\n') {
            if (!s.isFull()) {
                s.push(ch);
            }
        }

        System.out.println("Your name reversed is: " );
        while (!s.isEmpty()) {
            System.out.print(s.pop());
        }
    }
}
