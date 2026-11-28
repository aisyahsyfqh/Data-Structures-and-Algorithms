/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

// Name: NOR AISYAH SYAFIQAH BINTI MOHD ZAHIB 
// PROGRAM: SMSK(KMA)
// COURSE: CSF3104
// LAB: CSF3104
// DATE: 17/11/25

public class Factorial {

    public static int factorial(int n) throws IllegalArgumentException {
        if (n < 0) {
            throw new IllegalArgumentException();
        } else if (n == 0) {
            return 1;
        } else {
            return n * factorial(n - 1);
        }
    }

}
