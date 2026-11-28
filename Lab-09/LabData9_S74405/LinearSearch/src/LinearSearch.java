/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/*
 * Name    : Nor Aisyah Syafiqah Binti Mohd Zahib
 * Program : SMSK (KMA)
 * Course  : CSF3104
 * Lab     : Lab 9
 * Date    : 29/12/2025
 */
public class LinearSearch {
    public static int search(int arr[], int N, int x) {

        // Ulang setiap elemen dalam array
        for (int i = 0; i < N; i++) {

            // Jika elemen sama dengan nilai yang dicari
            if (arr[i] == x) {
                return i;   // Pulangkan index jika jumpa
            }
        }

        // Pulangkan -1 jika nilai tidak dijumpai
        return -1;
    }
}