/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/*
 * Name    : Nor Aisyah Syafiqah Binti Mohd Zahib
 * Program : SMSK (KMA)
 * Course  : CSF3104
 * Lab     : Lab 9
 * Date    : 29/12/2025
 */

public class SearchExperiment {
    public static void main(String[] args) {

        // Inisialisasi array
        int arr[] = {10, 50, 30, 70, 80, 20, 90, 40};

        // Nilai yang ingin dicari
        int key = 30;

        // Panggil method linear search
        int result = LinearSearch.search(arr, arr.length, key);

        // Paparkan keputusan carian
        if (result == -1) {
            System.out.println("Element not found");   // Jika tidak jumpa
        } else {
            System.out.println("Element found at index: " + result); // Jika jumpa
        }
    }
}