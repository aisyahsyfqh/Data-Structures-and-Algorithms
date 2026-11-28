/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
public class TestSorting {

    public static void main(String[] args) {

        // Set sizes
        int[] sizes = {100, 1000, 10000};

        // Table header
        System.out.println("Quick Sort Runtime (ms)");
        System.out.println("-----------------------");

        for (int size : sizes) {

            // Generate random numbers
            int[] data = new int[size];
            for (int i = 0; i < size; i++) {
                data[i] = (int)(Math.random() * 100000) + 1; // 1 to 100,000
            }

            // Apply Quick Sor
            QuickSorting qs = new QuickSorting(); // gunakan class dari Task 1

            long startTime = System.currentTimeMillis();
            qs.QuickSort(data);
            long endTime = System.currentTimeMillis();

            long runTime = endTime - startTime;

            // Print result for this set
            System.out.println("Set " + size + " : " + runTime + " ms");
        }
    }
}

